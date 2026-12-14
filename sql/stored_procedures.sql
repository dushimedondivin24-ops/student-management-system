USE student_management_system;

DROP PROCEDURE IF EXISTS sp_combo_departments;
DROP PROCEDURE IF EXISTS sp_combo_courses;
DROP PROCEDURE IF EXISTS sp_combo_classes;
DROP PROCEDURE IF EXISTS sp_combo_years;
DROP PROCEDURE IF EXISTS sp_student_name;
DROP PROCEDURE IF EXISTS sp_dashboard_counts;
DROP PROCEDURE IF EXISTS sp_recent_students;
DROP PROCEDURE IF EXISTS sp_recent_enrollments;
DROP PROCEDURE IF EXISTS sp_student_list;
DROP PROCEDURE IF EXISTS sp_student_get;
DROP PROCEDURE IF EXISTS sp_student_add;
DROP PROCEDURE IF EXISTS sp_student_update;
DROP PROCEDURE IF EXISTS sp_student_delete;
DROP PROCEDURE IF EXISTS sp_course_list;
DROP PROCEDURE IF EXISTS sp_course_get;
DROP PROCEDURE IF EXISTS sp_course_add;
DROP PROCEDURE IF EXISTS sp_course_update;
DROP PROCEDURE IF EXISTS sp_course_delete;
DROP PROCEDURE IF EXISTS sp_class_list;
DROP PROCEDURE IF EXISTS sp_class_get;
DROP PROCEDURE IF EXISTS sp_class_add;
DROP PROCEDURE IF EXISTS sp_class_update;
DROP PROCEDURE IF EXISTS sp_class_delete;
DROP PROCEDURE IF EXISTS sp_enrollment_list;
DROP PROCEDURE IF EXISTS sp_enrollment_get;
DROP PROCEDURE IF EXISTS sp_enrollment_add;
DROP PROCEDURE IF EXISTS sp_enrollment_update;
DROP PROCEDURE IF EXISTS sp_enrollment_delete;
DROP PROCEDURE IF EXISTS sp_enrollment_cancel;
DROP PROCEDURE IF EXISTS sp_attendance_list;
DROP PROCEDURE IF EXISTS sp_attendance_get;
DROP PROCEDURE IF EXISTS sp_attendance_add;
DROP PROCEDURE IF EXISTS sp_attendance_update;
DROP PROCEDURE IF EXISTS sp_attendance_delete;
DROP PROCEDURE IF EXISTS sp_exam_list;
DROP PROCEDURE IF EXISTS sp_exam_get;
DROP PROCEDURE IF EXISTS sp_exam_add;
DROP PROCEDURE IF EXISTS sp_exam_update;
DROP PROCEDURE IF EXISTS sp_exam_delete;
DROP PROCEDURE IF EXISTS sp_result_get;
DROP PROCEDURE IF EXISTS sp_result_save;
DROP PROCEDURE IF EXISTS sp_result_delete;
DROP PROCEDURE IF EXISTS sp_payment_list;
DROP PROCEDURE IF EXISTS sp_payment_get;
DROP PROCEDURE IF EXISTS sp_payment_add;
DROP PROCEDURE IF EXISTS sp_payment_update;
DROP PROCEDURE IF EXISTS sp_payment_delete;
DROP PROCEDURE IF EXISTS sp_report_students;
DROP PROCEDURE IF EXISTS sp_report_courses;
DROP PROCEDURE IF EXISTS sp_report_attendance;
DROP PROCEDURE IF EXISTS sp_report_examinations;
DROP PROCEDURE IF EXISTS sp_report_payments;

DELIMITER $$

CREATE PROCEDURE sp_combo_departments()
BEGIN
    SELECT department_id, department_name FROM departments ORDER BY department_name;
END$$

CREATE PROCEDURE sp_combo_courses()
BEGIN
    SELECT course_id, course_name FROM courses ORDER BY course_name;
END$$

CREATE PROCEDURE sp_combo_classes()
BEGIN
    SELECT class_id, class_name FROM classes ORDER BY class_name;
END$$

CREATE PROCEDURE sp_combo_years()
BEGIN
    SELECT academic_year_id, year_label FROM academic_years ORDER BY year_label;
END$$

CREATE PROCEDURE sp_student_name(IN p_student_id INT)
BEGIN
    SELECT CONCAT(first_name, ' ', last_name) FROM students WHERE student_id = p_student_id;
END$$

CREATE PROCEDURE sp_dashboard_counts()
BEGIN
    SELECT (SELECT COUNT(*) FROM students),
           (SELECT COUNT(*) FROM enrollments),
           (SELECT COUNT(*) FROM courses),
           (SELECT COUNT(*) FROM payments);
END$$

CREATE PROCEDURE sp_recent_students()
BEGIN
    SELECT s.student_id, CONCAT(s.first_name, ' ', s.last_name), d.department_name, c.course_name, s.status
    FROM students s
    LEFT JOIN departments d ON s.department_id = d.department_id
    LEFT JOIN courses c ON s.course_id = c.course_id
    ORDER BY s.student_id DESC
    LIMIT 10;
END$$

CREATE PROCEDURE sp_recent_enrollments()
BEGIN
    SELECT e.enrollment_id, CONCAT(s.first_name, ' ', s.last_name), c.course_name, e.enrollment_date, e.status
    FROM enrollments e
    JOIN students s ON e.student_id = s.student_id
    JOIN courses c ON e.course_id = c.course_id
    ORDER BY e.enrollment_id DESC
    LIMIT 10;
END$$

CREATE PROCEDURE sp_student_list()
BEGIN
    SELECT s.student_id, s.first_name, s.last_name, s.gender, s.email, s.phone,
           d.department_name, c.course_name, cl.class_name, s.status
    FROM students s
    LEFT JOIN departments d ON s.department_id = d.department_id
    LEFT JOIN courses c ON s.course_id = c.course_id
    LEFT JOIN classes cl ON s.class_id = cl.class_id
    ORDER BY s.student_id DESC;
END$$

CREATE PROCEDURE sp_student_get(IN p_student_id INT)
BEGIN
    SELECT first_name, last_name, gender, date_of_birth, email, phone, address, guardian_name, guardian_phone,
           department_id, course_id, class_id, enrollment_date, status
    FROM students
    WHERE student_id = p_student_id;
END$$

CREATE PROCEDURE sp_student_add(
    IN p_first_name VARCHAR(50), IN p_last_name VARCHAR(50), IN p_gender VARCHAR(10), IN p_date_of_birth DATE,
    IN p_email VARCHAR(100), IN p_phone VARCHAR(20), IN p_address VARCHAR(255), IN p_guardian_name VARCHAR(100),
    IN p_guardian_phone VARCHAR(20), IN p_department_id INT, IN p_course_id INT, IN p_class_id INT,
    IN p_enrollment_date DATE, IN p_status VARCHAR(20))
BEGIN
    DECLARE new_id INT;
    INSERT INTO students (registration_no, first_name, last_name, gender, date_of_birth, email, phone, address,
                          guardian_name, guardian_phone, department_id, course_id, class_id, enrollment_date, status)
    VALUES (LEFT(REPLACE(UUID(), '-', ''), 20), p_first_name, p_last_name, p_gender, p_date_of_birth, p_email, p_phone,
            p_address, p_guardian_name, p_guardian_phone, p_department_id, p_course_id, p_class_id, p_enrollment_date, p_status);
    SET new_id = LAST_INSERT_ID();
    UPDATE students SET registration_no = CONCAT('STU-', LPAD(new_id, 4, '0')) WHERE student_id = new_id;
    SELECT new_id;
END$$

CREATE PROCEDURE sp_student_update(
    IN p_first_name VARCHAR(50), IN p_last_name VARCHAR(50), IN p_gender VARCHAR(10), IN p_date_of_birth DATE,
    IN p_email VARCHAR(100), IN p_phone VARCHAR(20), IN p_address VARCHAR(255), IN p_guardian_name VARCHAR(100),
    IN p_guardian_phone VARCHAR(20), IN p_department_id INT, IN p_course_id INT, IN p_class_id INT,
    IN p_enrollment_date DATE, IN p_status VARCHAR(20), IN p_student_id INT)
BEGIN
    UPDATE students
    SET first_name = p_first_name, last_name = p_last_name, gender = p_gender, date_of_birth = p_date_of_birth,
        email = p_email, phone = p_phone, address = p_address, guardian_name = p_guardian_name,
        guardian_phone = p_guardian_phone, department_id = p_department_id, course_id = p_course_id,
        class_id = p_class_id, enrollment_date = p_enrollment_date, status = p_status
    WHERE student_id = p_student_id;
END$$

CREATE PROCEDURE sp_student_delete(IN p_student_id INT)
BEGIN
    DELETE FROM students WHERE student_id = p_student_id;
END$$

CREATE PROCEDURE sp_course_list()
BEGIN
    SELECT course_id, course_code, course_name, duration, status FROM courses ORDER BY course_id DESC;
END$$

CREATE PROCEDURE sp_course_get(IN p_course_id INT)
BEGIN
    SELECT course_name, course_code, duration, status, description FROM courses WHERE course_id = p_course_id;
END$$

CREATE PROCEDURE sp_course_add(IN p_course_name VARCHAR(100), IN p_course_code VARCHAR(20), IN p_duration VARCHAR(30),
                               IN p_status VARCHAR(20), IN p_description VARCHAR(255))
BEGIN
    INSERT INTO courses (course_name, course_code, duration, status, description)
    VALUES (p_course_name, p_course_code, p_duration, p_status, p_description);
    SELECT LAST_INSERT_ID();
END$$

CREATE PROCEDURE sp_course_update(IN p_course_name VARCHAR(100), IN p_course_code VARCHAR(20), IN p_duration VARCHAR(30),
                                  IN p_status VARCHAR(20), IN p_description VARCHAR(255), IN p_course_id INT)
BEGIN
    UPDATE courses
    SET course_name = p_course_name, course_code = p_course_code, duration = p_duration,
        status = p_status, description = p_description
    WHERE course_id = p_course_id;
END$$

CREATE PROCEDURE sp_course_delete(IN p_course_id INT)
BEGIN
    DELETE FROM courses WHERE course_id = p_course_id;
END$$

CREATE PROCEDURE sp_class_list()
BEGIN
    SELECT cl.class_id, cl.class_name, c.course_name, y.year_label, cl.max_capacity, cl.status
    FROM classes cl
    JOIN courses c ON cl.course_id = c.course_id
    JOIN academic_years y ON cl.academic_year_id = y.academic_year_id
    ORDER BY cl.class_id DESC;
END$$

CREATE PROCEDURE sp_class_get(IN p_class_id INT)
BEGIN
    SELECT class_name, course_id, academic_year_id, max_capacity, status FROM classes WHERE class_id = p_class_id;
END$$

CREATE PROCEDURE sp_class_add(IN p_class_name VARCHAR(50), IN p_course_id INT, IN p_academic_year_id INT,
                              IN p_max_capacity INT, IN p_status VARCHAR(20))
BEGIN
    INSERT INTO classes (class_name, course_id, academic_year_id, max_capacity, status)
    VALUES (p_class_name, p_course_id, p_academic_year_id, p_max_capacity, p_status);
    SELECT LAST_INSERT_ID();
END$$

CREATE PROCEDURE sp_class_update(IN p_class_name VARCHAR(50), IN p_course_id INT, IN p_academic_year_id INT,
                                 IN p_max_capacity INT, IN p_status VARCHAR(20), IN p_class_id INT)
BEGIN
    UPDATE classes
    SET class_name = p_class_name, course_id = p_course_id, academic_year_id = p_academic_year_id,
        max_capacity = p_max_capacity, status = p_status
    WHERE class_id = p_class_id;
END$$

CREATE PROCEDURE sp_class_delete(IN p_class_id INT)
BEGIN
    DELETE FROM classes WHERE class_id = p_class_id;
END$$

CREATE PROCEDURE sp_enrollment_list()
BEGIN
    SELECT e.enrollment_id, e.student_id, CONCAT(s.first_name, ' ', s.last_name), c.course_name,
           d.department_name, cl.class_name, y.year_label, e.enrollment_date, e.status
    FROM enrollments e
    JOIN students s ON e.student_id = s.student_id
    JOIN courses c ON e.course_id = c.course_id
    LEFT JOIN departments d ON c.department_id = d.department_id
    LEFT JOIN classes cl ON e.class_id = cl.class_id
    JOIN academic_years y ON e.academic_year_id = y.academic_year_id
    ORDER BY e.enrollment_id DESC;
END$$

CREATE PROCEDURE sp_enrollment_get(IN p_enrollment_id INT)
BEGIN
    SELECT e.student_id, e.course_id, c.department_id, e.class_id, e.academic_year_id, e.enrollment_date, e.status
    FROM enrollments e
    JOIN courses c ON e.course_id = c.course_id
    WHERE e.enrollment_id = p_enrollment_id;
END$$

CREATE PROCEDURE sp_enrollment_add(IN p_student_id INT, IN p_course_id INT, IN p_class_id INT,
                                   IN p_academic_year_id INT, IN p_enrollment_date DATE, IN p_status VARCHAR(20))
BEGIN
    INSERT INTO enrollments (student_id, course_id, class_id, academic_year_id, enrollment_date, status)
    VALUES (p_student_id, p_course_id, p_class_id, p_academic_year_id, p_enrollment_date, p_status);
    SELECT LAST_INSERT_ID();
END$$

CREATE PROCEDURE sp_enrollment_update(IN p_student_id INT, IN p_course_id INT, IN p_class_id INT,
                                      IN p_academic_year_id INT, IN p_enrollment_date DATE, IN p_status VARCHAR(20),
                                      IN p_enrollment_id INT)
BEGIN
    UPDATE enrollments
    SET student_id = p_student_id, course_id = p_course_id, class_id = p_class_id,
        academic_year_id = p_academic_year_id, enrollment_date = p_enrollment_date, status = p_status
    WHERE enrollment_id = p_enrollment_id;
END$$

CREATE PROCEDURE sp_enrollment_delete(IN p_enrollment_id INT)
BEGIN
    DELETE FROM enrollments WHERE enrollment_id = p_enrollment_id;
END$$

CREATE PROCEDURE sp_enrollment_cancel(IN p_enrollment_id INT)
BEGIN
    UPDATE enrollments SET status = 'Cancelled' WHERE enrollment_id = p_enrollment_id;
END$$

CREATE PROCEDURE sp_attendance_list()
BEGIN
    SELECT a.attendance_id, a.student_id, CONCAT(s.first_name, ' ', s.last_name), c.course_name,
           cl.class_name, a.attendance_date, a.status
    FROM attendance a
    JOIN students s ON a.student_id = s.student_id
    JOIN courses c ON a.course_id = c.course_id
    JOIN classes cl ON a.class_id = cl.class_id
    ORDER BY a.attendance_date DESC, a.attendance_id DESC;
END$$

CREATE PROCEDURE sp_attendance_get(IN p_attendance_id INT)
BEGIN
    SELECT student_id, course_id, class_id, attendance_date, status FROM attendance WHERE attendance_id = p_attendance_id;
END$$

CREATE PROCEDURE sp_attendance_add(IN p_student_id INT, IN p_course_id INT, IN p_class_id INT,
                                   IN p_attendance_date DATE, IN p_status VARCHAR(20))
BEGIN
    INSERT INTO attendance (student_id, course_id, class_id, attendance_date, status)
    VALUES (p_student_id, p_course_id, p_class_id, p_attendance_date, p_status);
    SELECT LAST_INSERT_ID();
END$$

CREATE PROCEDURE sp_attendance_update(IN p_student_id INT, IN p_course_id INT, IN p_class_id INT,
                                      IN p_attendance_date DATE, IN p_status VARCHAR(20), IN p_attendance_id INT)
BEGIN
    UPDATE attendance
    SET student_id = p_student_id, course_id = p_course_id, class_id = p_class_id,
        attendance_date = p_attendance_date, status = p_status
    WHERE attendance_id = p_attendance_id;
END$$

CREATE PROCEDURE sp_attendance_delete(IN p_attendance_id INT)
BEGIN
    DELETE FROM attendance WHERE attendance_id = p_attendance_id;
END$$

CREATE PROCEDURE sp_exam_list()
BEGIN
    SELECT e.exam_id, e.exam_name, c.course_name, cl.class_name, r.student_id,
           CONCAT(s.first_name, ' ', s.last_name), e.exam_date, e.total_marks, r.marks_obtained, r.grade, r.remarks
    FROM examinations e
    JOIN courses c ON e.course_id = c.course_id
    JOIN classes cl ON e.class_id = cl.class_id
    LEFT JOIN results r ON r.exam_id = e.exam_id
    LEFT JOIN students s ON r.student_id = s.student_id
    ORDER BY e.exam_id DESC, s.last_name;
END$$

CREATE PROCEDURE sp_exam_get(IN p_exam_id INT)
BEGIN
    SELECT exam_name, course_id, class_id, exam_date, total_marks FROM examinations WHERE exam_id = p_exam_id;
END$$

CREATE PROCEDURE sp_exam_add(IN p_exam_name VARCHAR(100), IN p_course_id INT, IN p_class_id INT,
                             IN p_exam_date DATE, IN p_total_marks DECIMAL(6,2))
BEGIN
    INSERT INTO examinations (exam_name, course_id, class_id, exam_date, total_marks)
    VALUES (p_exam_name, p_course_id, p_class_id, p_exam_date, p_total_marks);
    SELECT LAST_INSERT_ID();
END$$

CREATE PROCEDURE sp_exam_update(IN p_exam_name VARCHAR(100), IN p_course_id INT, IN p_class_id INT,
                                IN p_exam_date DATE, IN p_total_marks DECIMAL(6,2), IN p_exam_id INT)
BEGIN
    UPDATE examinations
    SET exam_name = p_exam_name, course_id = p_course_id, class_id = p_class_id,
        exam_date = p_exam_date, total_marks = p_total_marks
    WHERE exam_id = p_exam_id;
END$$

CREATE PROCEDURE sp_exam_delete(IN p_exam_id INT)
BEGIN
    DELETE FROM examinations WHERE exam_id = p_exam_id;
END$$

CREATE PROCEDURE sp_result_get(IN p_exam_id INT, IN p_student_id INT)
BEGIN
    SELECT marks_obtained, grade, remarks FROM results WHERE exam_id = p_exam_id AND student_id = p_student_id;
END$$

CREATE PROCEDURE sp_result_save(IN p_exam_id INT, IN p_student_id INT, IN p_marks DECIMAL(6,2),
                                IN p_grade VARCHAR(2), IN p_remarks VARCHAR(255))
BEGIN
    INSERT INTO results (exam_id, student_id, marks_obtained, grade, remarks)
    VALUES (p_exam_id, p_student_id, p_marks, p_grade, p_remarks)
    ON DUPLICATE KEY UPDATE marks_obtained = p_marks, grade = p_grade, remarks = p_remarks;
END$$

CREATE PROCEDURE sp_result_delete(IN p_exam_id INT, IN p_student_id INT)
BEGIN
    DELETE FROM results WHERE exam_id = p_exam_id AND student_id = p_student_id;
END$$

CREATE PROCEDURE sp_payment_list()
BEGIN
    SELECT p.payment_id, p.student_id, CONCAT(s.first_name, ' ', s.last_name), p.payment_type,
           p.amount, p.payment_date, p.payment_method, p.payment_status, p.reference_number
    FROM payments p
    JOIN students s ON p.student_id = s.student_id
    ORDER BY p.payment_id DESC;
END$$

CREATE PROCEDURE sp_payment_get(IN p_payment_id INT)
BEGIN
    SELECT student_id, payment_type, amount, payment_date, payment_method, payment_status, reference_number
    FROM payments
    WHERE payment_id = p_payment_id;
END$$

CREATE PROCEDURE sp_payment_add(IN p_student_id INT, IN p_payment_type VARCHAR(30), IN p_amount DECIMAL(12,2),
                                IN p_payment_date DATE, IN p_payment_method VARCHAR(30), IN p_payment_status VARCHAR(20),
                                IN p_reference_number VARCHAR(50))
BEGIN
    INSERT INTO payments (student_id, payment_type, amount, payment_date, payment_method, payment_status, reference_number)
    VALUES (p_student_id, p_payment_type, p_amount, p_payment_date, p_payment_method, p_payment_status, p_reference_number);
    SELECT LAST_INSERT_ID();
END$$

CREATE PROCEDURE sp_payment_update(IN p_student_id INT, IN p_payment_type VARCHAR(30), IN p_amount DECIMAL(12,2),
                                   IN p_payment_date DATE, IN p_payment_method VARCHAR(30), IN p_payment_status VARCHAR(20),
                                   IN p_reference_number VARCHAR(50), IN p_payment_id INT)
BEGIN
    UPDATE payments
    SET student_id = p_student_id, payment_type = p_payment_type, amount = p_amount, payment_date = p_payment_date,
        payment_method = p_payment_method, payment_status = p_payment_status, reference_number = p_reference_number
    WHERE payment_id = p_payment_id;
END$$

CREATE PROCEDURE sp_payment_delete(IN p_payment_id INT)
BEGIN
    DELETE FROM payments WHERE payment_id = p_payment_id;
END$$

CREATE PROCEDURE sp_report_students(IN p_type VARCHAR(20), IN p_department_id INT, IN p_year_id INT,
                                    IN p_from DATE, IN p_to DATE)
BEGIN
    IF p_type = 'Summary' THEN
        SELECT IFNULL(d.department_name, 'No department') AS 'Department', COUNT(*) AS 'Total'
        FROM students s
        LEFT JOIN departments d ON s.department_id = d.department_id
        WHERE (p_department_id IS NULL OR s.department_id = p_department_id)
          AND (p_from IS NULL OR s.enrollment_date >= p_from)
          AND (p_to IS NULL OR s.enrollment_date <= p_to)
        GROUP BY d.department_name
        ORDER BY d.department_name;
    ELSEIF p_type = 'Statistical' THEN
        SELECT IFNULL(s.status, '-') AS 'Status', COUNT(*) AS 'Total'
        FROM students s
        WHERE (p_department_id IS NULL OR s.department_id = p_department_id)
          AND (p_from IS NULL OR s.enrollment_date >= p_from)
          AND (p_to IS NULL OR s.enrollment_date <= p_to)
        GROUP BY s.status
        ORDER BY s.status;
    ELSE
        SELECT s.registration_no AS 'Reg. No', CONCAT(s.first_name, ' ', s.last_name) AS 'Name', s.gender AS 'Gender',
               s.email AS 'Email', s.phone AS 'Phone', d.department_name AS 'Department', c.course_name AS 'Course',
               s.enrollment_date AS 'Enrolled', s.status AS 'Status'
        FROM students s
        LEFT JOIN departments d ON s.department_id = d.department_id
        LEFT JOIN courses c ON s.course_id = c.course_id
        WHERE (p_department_id IS NULL OR s.department_id = p_department_id)
          AND (p_from IS NULL OR s.enrollment_date >= p_from)
          AND (p_to IS NULL OR s.enrollment_date <= p_to);
    END IF;
END$$

CREATE PROCEDURE sp_report_courses(IN p_type VARCHAR(20), IN p_department_id INT, IN p_year_id INT,
                                   IN p_from DATE, IN p_to DATE)
BEGIN
    IF p_type = 'Summary' THEN
        SELECT IFNULL(d.department_name, 'No department') AS 'Department', COUNT(*) AS 'Total'
        FROM courses c
        LEFT JOIN departments d ON c.department_id = d.department_id
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id)
        GROUP BY d.department_name
        ORDER BY d.department_name;
    ELSEIF p_type = 'Statistical' THEN
        SELECT IFNULL(c.status, '-') AS 'Status', COUNT(*) AS 'Total'
        FROM courses c
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id)
        GROUP BY c.status
        ORDER BY c.status;
    ELSE
        SELECT c.course_code AS 'Code', c.course_name AS 'Course', d.department_name AS 'Department',
               c.duration AS 'Duration', c.status AS 'Status'
        FROM courses c
        LEFT JOIN departments d ON c.department_id = d.department_id
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id);
    END IF;
END$$

CREATE PROCEDURE sp_report_attendance(IN p_type VARCHAR(20), IN p_department_id INT, IN p_year_id INT,
                                      IN p_from DATE, IN p_to DATE)
BEGIN
    IF p_type = 'Summary' THEN
        SELECT IFNULL(d.department_name, 'No department') AS 'Department', COUNT(*) AS 'Total'
        FROM attendance a
        JOIN courses c ON a.course_id = c.course_id
        JOIN classes cl ON a.class_id = cl.class_id
        LEFT JOIN departments d ON c.department_id = d.department_id
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id)
          AND (p_year_id IS NULL OR cl.academic_year_id = p_year_id)
          AND (p_from IS NULL OR a.attendance_date >= p_from)
          AND (p_to IS NULL OR a.attendance_date <= p_to)
        GROUP BY d.department_name
        ORDER BY d.department_name;
    ELSEIF p_type = 'Statistical' THEN
        SELECT IFNULL(a.status, '-') AS 'Status', COUNT(*) AS 'Total'
        FROM attendance a
        JOIN courses c ON a.course_id = c.course_id
        JOIN classes cl ON a.class_id = cl.class_id
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id)
          AND (p_year_id IS NULL OR cl.academic_year_id = p_year_id)
          AND (p_from IS NULL OR a.attendance_date >= p_from)
          AND (p_to IS NULL OR a.attendance_date <= p_to)
        GROUP BY a.status
        ORDER BY a.status;
    ELSE
        SELECT a.attendance_date AS 'Date', CONCAT(s.first_name, ' ', s.last_name) AS 'Student',
               c.course_name AS 'Course', cl.class_name AS 'Class', a.status AS 'Status'
        FROM attendance a
        JOIN students s ON a.student_id = s.student_id
        JOIN courses c ON a.course_id = c.course_id
        JOIN classes cl ON a.class_id = cl.class_id
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id)
          AND (p_year_id IS NULL OR cl.academic_year_id = p_year_id)
          AND (p_from IS NULL OR a.attendance_date >= p_from)
          AND (p_to IS NULL OR a.attendance_date <= p_to);
    END IF;
END$$

CREATE PROCEDURE sp_report_examinations(IN p_type VARCHAR(20), IN p_department_id INT, IN p_year_id INT,
                                        IN p_from DATE, IN p_to DATE)
BEGIN
    IF p_type = 'Summary' THEN
        SELECT IFNULL(d.department_name, 'No department') AS 'Department', COUNT(*) AS 'Total'
        FROM results r
        JOIN examinations e ON r.exam_id = e.exam_id
        JOIN courses c ON e.course_id = c.course_id
        JOIN classes cl ON e.class_id = cl.class_id
        LEFT JOIN departments d ON c.department_id = d.department_id
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id)
          AND (p_year_id IS NULL OR cl.academic_year_id = p_year_id)
          AND (p_from IS NULL OR e.exam_date >= p_from)
          AND (p_to IS NULL OR e.exam_date <= p_to)
        GROUP BY d.department_name
        ORDER BY d.department_name;
    ELSEIF p_type = 'Statistical' THEN
        SELECT IFNULL(r.grade, '-') AS 'Grade', COUNT(*) AS 'Total'
        FROM results r
        JOIN examinations e ON r.exam_id = e.exam_id
        JOIN courses c ON e.course_id = c.course_id
        JOIN classes cl ON e.class_id = cl.class_id
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id)
          AND (p_year_id IS NULL OR cl.academic_year_id = p_year_id)
          AND (p_from IS NULL OR e.exam_date >= p_from)
          AND (p_to IS NULL OR e.exam_date <= p_to)
        GROUP BY r.grade
        ORDER BY r.grade;
    ELSE
        SELECT e.exam_name AS 'Examination', e.exam_date AS 'Date', c.course_name AS 'Course', cl.class_name AS 'Class',
               CONCAT(s.first_name, ' ', s.last_name) AS 'Student', r.marks_obtained AS 'Marks',
               e.total_marks AS 'Total', r.grade AS 'Grade'
        FROM results r
        JOIN examinations e ON r.exam_id = e.exam_id
        JOIN students s ON r.student_id = s.student_id
        JOIN courses c ON e.course_id = c.course_id
        JOIN classes cl ON e.class_id = cl.class_id
        WHERE (p_department_id IS NULL OR c.department_id = p_department_id)
          AND (p_year_id IS NULL OR cl.academic_year_id = p_year_id)
          AND (p_from IS NULL OR e.exam_date >= p_from)
          AND (p_to IS NULL OR e.exam_date <= p_to);
    END IF;
END$$

CREATE PROCEDURE sp_report_payments(IN p_type VARCHAR(20), IN p_department_id INT, IN p_year_id INT,
                                    IN p_from DATE, IN p_to DATE)
BEGIN
    IF p_type = 'Summary' THEN
        SELECT IFNULL(d.department_name, 'No department') AS 'Department', COUNT(*) AS 'Total', SUM(p.amount) AS 'Amount'
        FROM payments p
        JOIN students s ON p.student_id = s.student_id
        LEFT JOIN departments d ON s.department_id = d.department_id
        WHERE (p_department_id IS NULL OR s.department_id = p_department_id)
          AND (p_year_id IS NULL OR p.academic_year_id = p_year_id)
          AND (p_from IS NULL OR p.payment_date >= p_from)
          AND (p_to IS NULL OR p.payment_date <= p_to)
        GROUP BY d.department_name
        ORDER BY d.department_name;
    ELSEIF p_type = 'Statistical' THEN
        SELECT IFNULL(p.payment_status, '-') AS 'Status', COUNT(*) AS 'Total', SUM(p.amount) AS 'Amount'
        FROM payments p
        JOIN students s ON p.student_id = s.student_id
        WHERE (p_department_id IS NULL OR s.department_id = p_department_id)
          AND (p_year_id IS NULL OR p.academic_year_id = p_year_id)
          AND (p_from IS NULL OR p.payment_date >= p_from)
          AND (p_to IS NULL OR p.payment_date <= p_to)
        GROUP BY p.payment_status
        ORDER BY p.payment_status;
    ELSE
        SELECT p.payment_date AS 'Date', CONCAT(s.first_name, ' ', s.last_name) AS 'Student',
               p.payment_type AS 'Type', p.amount AS 'Amount', p.payment_method AS 'Method',
               p.payment_status AS 'Status', p.reference_number AS 'Reference'
        FROM payments p
        JOIN students s ON p.student_id = s.student_id
        WHERE (p_department_id IS NULL OR s.department_id = p_department_id)
          AND (p_year_id IS NULL OR p.academic_year_id = p_year_id)
          AND (p_from IS NULL OR p.payment_date >= p_from)
          AND (p_to IS NULL OR p.payment_date <= p_to);
    END IF;
END$$

DELIMITER ;
