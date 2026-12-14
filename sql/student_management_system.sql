DROP DATABASE IF EXISTS student_management_system;
CREATE DATABASE student_management_system
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE student_management_system;

CREATE TABLE users (
    user_id         INT AUTO_INCREMENT PRIMARY KEY,
    username        VARCHAR(50)  NOT NULL UNIQUE,
    password_hash   VARCHAR(255) NOT NULL,
    full_name       VARCHAR(100) NOT NULL,
    email           VARCHAR(100) UNIQUE,
    role            ENUM('Administrator','Registrar','Teacher') NOT NULL DEFAULT 'Administrator',
    status          ENUM('Active','Inactive') NOT NULL DEFAULT 'Active',
    last_login      DATETIME NULL,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE academic_years (
    academic_year_id INT AUTO_INCREMENT PRIMARY KEY,
    year_label       VARCHAR(9)  NOT NULL UNIQUE,
    start_date       DATE        NOT NULL,
    end_date         DATE        NOT NULL,
    is_current       BOOLEAN     NOT NULL DEFAULT FALSE,
    CONSTRAINT chk_academic_year_dates CHECK (end_date > start_date)
) ENGINE=InnoDB;

CREATE TABLE departments (
    department_id    INT AUTO_INCREMENT PRIMARY KEY,
    department_name  VARCHAR(100) NOT NULL UNIQUE,
    head_teacher_id  INT NULL,
    description      VARCHAR(255),
    office_location  VARCHAR(100),
    contact_email    VARCHAR(100),
    contact_phone    VARCHAR(20),
    created_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE teachers (
    teacher_id      INT AUTO_INCREMENT PRIMARY KEY,
    first_name      VARCHAR(50)  NOT NULL,
    last_name       VARCHAR(50)  NOT NULL,
    gender          ENUM('Male','Female') NOT NULL,
    email           VARCHAR(100) UNIQUE,
    phone           VARCHAR(20),
    address         VARCHAR(255),
    department_id   INT NULL,
    specialization  VARCHAR(100),
    hire_date       DATE,
    status          ENUM('Active','On Leave','Inactive') NOT NULL DEFAULT 'Active',
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_teacher_department FOREIGN KEY (department_id)
        REFERENCES departments (department_id) ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB;

ALTER TABLE departments
    ADD CONSTRAINT fk_department_head FOREIGN KEY (head_teacher_id)
        REFERENCES teachers (teacher_id) ON UPDATE CASCADE ON DELETE SET NULL;

CREATE TABLE courses (
    course_id       INT AUTO_INCREMENT PRIMARY KEY,
    course_code     VARCHAR(20)  NOT NULL UNIQUE,
    course_name     VARCHAR(100) NOT NULL,
    department_id   INT NULL,
    description     VARCHAR(255),
    duration        VARCHAR(30),
    teacher_id      INT NULL,
    status          ENUM('Active','Inactive') NOT NULL DEFAULT 'Active',
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_course_department FOREIGN KEY (department_id)
        REFERENCES departments (department_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_course_teacher FOREIGN KEY (teacher_id)
        REFERENCES teachers (teacher_id) ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE classes (
    class_id          INT AUTO_INCREMENT PRIMARY KEY,
    class_name        VARCHAR(50) NOT NULL,
    course_id         INT NOT NULL,
    academic_year_id  INT NOT NULL,
    class_teacher_id  INT NULL,
    max_capacity      INT NOT NULL DEFAULT 40,
    status            ENUM('Open','Full','Closed') NOT NULL DEFAULT 'Open',
    CONSTRAINT uq_class_per_year UNIQUE (class_name, academic_year_id),
    CONSTRAINT chk_class_capacity CHECK (max_capacity > 0),
    CONSTRAINT fk_class_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_class_year FOREIGN KEY (academic_year_id)
        REFERENCES academic_years (academic_year_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_class_teacher FOREIGN KEY (class_teacher_id)
        REFERENCES teachers (teacher_id) ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE students (
    student_id        INT AUTO_INCREMENT PRIMARY KEY,
    registration_no   VARCHAR(20)  NOT NULL UNIQUE,
    first_name        VARCHAR(50)  NOT NULL,
    last_name         VARCHAR(50)  NOT NULL,
    gender            ENUM('Male','Female') NOT NULL,
    date_of_birth     DATE,
    email             VARCHAR(100) UNIQUE,
    phone             VARCHAR(20),
    address           VARCHAR(255),
    guardian_name     VARCHAR(100),
    guardian_phone    VARCHAR(20),
    department_id     INT NULL,
    course_id         INT NULL,
    class_id          INT NULL,
    enrollment_date   DATE,
    status            ENUM('Active','Inactive','Graduated','Suspended') NOT NULL DEFAULT 'Active',
    created_at        TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_student_department FOREIGN KEY (department_id)
        REFERENCES departments (department_id) ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT fk_student_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id) ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT fk_student_class FOREIGN KEY (class_id)
        REFERENCES classes (class_id) ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE enrollments (
    enrollment_id     INT AUTO_INCREMENT PRIMARY KEY,
    student_id        INT NOT NULL,
    course_id         INT NOT NULL,
    class_id          INT NULL,
    academic_year_id  INT NOT NULL,
    enrollment_date   DATE NOT NULL,
    status            ENUM('Enrolled','Pending','Completed','Cancelled') NOT NULL DEFAULT 'Enrolled',
    CONSTRAINT uq_enrollment UNIQUE (student_id, course_id, academic_year_id),
    CONSTRAINT fk_enrollment_student FOREIGN KEY (student_id)
        REFERENCES students (student_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_enrollment_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_enrollment_class FOREIGN KEY (class_id)
        REFERENCES classes (class_id) ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT fk_enrollment_year FOREIGN KEY (academic_year_id)
        REFERENCES academic_years (academic_year_id) ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE attendance (
    attendance_id     INT AUTO_INCREMENT PRIMARY KEY,
    student_id        INT NOT NULL,
    class_id          INT NOT NULL,
    course_id         INT NOT NULL,
    attendance_date   DATE NOT NULL,
    status            ENUM('Present','Absent','Late','Excused') NOT NULL DEFAULT 'Present',
    recorded_by       INT NULL,
    recorded_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_attendance UNIQUE (student_id, course_id, attendance_date),
    CONSTRAINT fk_attendance_student FOREIGN KEY (student_id)
        REFERENCES students (student_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_attendance_class FOREIGN KEY (class_id)
        REFERENCES classes (class_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_attendance_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_attendance_user FOREIGN KEY (recorded_by)
        REFERENCES users (user_id) ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE examinations (
    exam_id           INT AUTO_INCREMENT PRIMARY KEY,
    exam_name         VARCHAR(100) NOT NULL,
    course_id         INT NOT NULL,
    class_id          INT NOT NULL,
    academic_year_id  INT NULL,
    exam_date         DATE NOT NULL,
    total_marks       DECIMAL(6,2) NOT NULL DEFAULT 100.00,
    CONSTRAINT chk_exam_total CHECK (total_marks > 0),
    CONSTRAINT fk_exam_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_exam_class FOREIGN KEY (class_id)
        REFERENCES classes (class_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_exam_year FOREIGN KEY (academic_year_id)
        REFERENCES academic_years (academic_year_id) ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE results (
    result_id         INT AUTO_INCREMENT PRIMARY KEY,
    exam_id           INT NOT NULL,
    student_id        INT NOT NULL,
    marks_obtained    DECIMAL(6,2) NOT NULL,
    grade             VARCHAR(2),
    remarks           VARCHAR(255),
    recorded_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_result UNIQUE (exam_id, student_id),
    CONSTRAINT chk_result_marks CHECK (marks_obtained >= 0),
    CONSTRAINT fk_result_exam FOREIGN KEY (exam_id)
        REFERENCES examinations (exam_id) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_result_student FOREIGN KEY (student_id)
        REFERENCES students (student_id) ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE payments (
    payment_id        INT AUTO_INCREMENT PRIMARY KEY,
    student_id        INT NOT NULL,
    payment_type      ENUM('Tuition Fee','Registration Fee','Examination Fee','Library Fee','Other') NOT NULL,
    amount            DECIMAL(12,2) NOT NULL,
    payment_date      DATE NOT NULL,
    payment_method    ENUM('Cash','Bank Transfer','Mobile Money','Card') NOT NULL,
    payment_status    ENUM('Paid','Pending','Partial','Refunded') NOT NULL DEFAULT 'Paid',
    reference_number  VARCHAR(50) UNIQUE,
    academic_year_id  INT NULL,
    recorded_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_payment_amount CHECK (amount > 0),
    CONSTRAINT fk_payment_student FOREIGN KEY (student_id)
        REFERENCES students (student_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_payment_year FOREIGN KEY (academic_year_id)
        REFERENCES academic_years (academic_year_id) ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE INDEX idx_students_name   ON students (last_name, first_name);
CREATE INDEX idx_teachers_name   ON teachers (last_name, first_name);
CREATE INDEX idx_courses_name    ON courses (course_name);
CREATE INDEX idx_attendance_date ON attendance (attendance_date);
CREATE INDEX idx_payments_date   ON payments (payment_date);

INSERT INTO users (username, password_hash, full_name, email, role)
VALUES ('admin', SHA2('admin123', 256), 'System Administrator', 'admin@university.edu', 'Administrator');

INSERT INTO academic_years (year_label, start_date, end_date, is_current) VALUES
    ('2025-2026', '2025-09-01', '2026-07-31', FALSE),
    ('2026-2027', '2026-09-01', '2027-07-31', TRUE),
    ('2027-2028', '2027-09-01', '2028-07-31', FALSE);
