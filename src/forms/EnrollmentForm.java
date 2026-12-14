package forms;

import database.DBHelper;
import models.UITheme;

public class EnrollmentForm extends javax.swing.JFrame {
    public EnrollmentForm() {
        initComponents();
        UITheme.polish(this);
        loadComboBoxes();
        loadRecords();
        clearForm();
        tblRecords.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelectedRecord();
            }
        });
        txtSearch.addActionListener(e -> DBHelper.filterTable(tblRecords, txtSearch.getText()));
        txtStudentId.addActionListener(e -> lookupStudentName());
        txtStudentId.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                lookupStudentName();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        rootPanel = new javax.swing.JPanel();
        sidebarPanel = new javax.swing.JPanel();
        lblSideAppName = new javax.swing.JLabel();
        lblSideAppSub = new javax.swing.JLabel();
        sideDivider = new javax.swing.JPanel();
        lblMenuHeader = new javax.swing.JLabel();
        navDashboard = new javax.swing.JButton();
        navStudents = new javax.swing.JButton();
        navCourses = new javax.swing.JButton();
        navClasses = new javax.swing.JButton();
        navEnrollments = new javax.swing.JButton();
        navAttendance = new javax.swing.JButton();
        navExaminations = new javax.swing.JButton();
        navPayments = new javax.swing.JButton();
        navReports = new javax.swing.JButton();
        sideDivider2 = new javax.swing.JPanel();
        topBarPanel = new javax.swing.JPanel();
        lblPageTitle = new javax.swing.JLabel();
        lblBreadcrumb = new javax.swing.JLabel();
        searchBox = new javax.swing.JPanel();
        txtGlobalSearch = new javax.swing.JTextField();
        topDivider = new javax.swing.JPanel();
        topBarLine = new javax.swing.JPanel();
        lblHeading = new javax.swing.JLabel();
        lblSubHeading = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        formCard = new javax.swing.JPanel();
        formHeaderTitle = new javax.swing.JLabel();
        formHeaderHint = new javax.swing.JLabel();
        formHeaderLine = new javax.swing.JPanel();
        lblEnrollmentId = new javax.swing.JLabel();
        txtEnrollmentId = new javax.swing.JTextField();
        lblStudentId = new javax.swing.JLabel();
        txtStudentId = new javax.swing.JTextField();
        lblStudentName = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        lblCourse = new javax.swing.JLabel();
        cmbCourse = new javax.swing.JComboBox<>();
        lblDepartment = new javax.swing.JLabel();
        cmbDepartment = new javax.swing.JComboBox<>();
        lblClass = new javax.swing.JLabel();
        cmbClass = new javax.swing.JComboBox<>();
        lblAcademicYear = new javax.swing.JLabel();
        cmbAcademicYear = new javax.swing.JComboBox<>();
        lblEnrollmentDate = new javax.swing.JLabel();
        txtEnrollmentDate = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        formFooterLine = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        tableCard = new javax.swing.JPanel();
        tableHeaderTitle = new javax.swing.JLabel();
        tableHeaderHint = new javax.swing.JLabel();
        tableHeaderLine = new javax.swing.JPanel();
        tableSearchBox = new javax.swing.JPanel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        scrollRecords = new javax.swing.JScrollPane();
        tblRecords = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Enrollment Management - Student Management System");
        setResizable(false);

        rootPanel.setPreferredSize(new java.awt.Dimension(1260, 700));
        rootPanel.setLayout(null);

        sidebarPanel.setLayout(null);

        lblSideAppName.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        lblSideAppName.setText("Student Management");
        sidebarPanel.add(lblSideAppName);
        lblSideAppName.setBounds(18, 14, 180, 18);

        lblSideAppSub.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lblSideAppSub.setText("University Admin ");
        sidebarPanel.add(lblSideAppSub);
        lblSideAppSub.setBounds(18, 32, 180, 16);

        sideDivider.setLayout(null);
        sidebarPanel.add(sideDivider);
        sideDivider.setBounds(16, 64, 178, 1);

        lblMenuHeader.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        lblMenuHeader.setText("MAIN MENU");
        sidebarPanel.add(lblMenuHeader);
        lblMenuHeader.setBounds(22, 74, 160, 16);

        navDashboard.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navDashboard.setText("Dashboard");
        navDashboard.setFocusPainted(false);
        navDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navDashboard.addActionListener(this::navDashboardActionPerformed);
        sidebarPanel.add(navDashboard);
        navDashboard.setBounds(10, 94, 190, 38);

        navStudents.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navStudents.setText("Students");
        navStudents.setFocusPainted(false);
        navStudents.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navStudents.addActionListener(this::navStudentsActionPerformed);
        sidebarPanel.add(navStudents);
        navStudents.setBounds(10, 134, 190, 38);

        navCourses.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navCourses.setText("Courses");
        navCourses.setFocusPainted(false);
        navCourses.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navCourses.addActionListener(this::navCoursesActionPerformed);
        sidebarPanel.add(navCourses);
        navCourses.setBounds(10, 174, 190, 38);

        navClasses.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navClasses.setText("Classes");
        navClasses.setFocusPainted(false);
        navClasses.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navClasses.addActionListener(this::navClassesActionPerformed);
        sidebarPanel.add(navClasses);
        navClasses.setBounds(10, 214, 190, 38);

        navEnrollments.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        navEnrollments.setText("Enrollments");
        navEnrollments.setFocusPainted(false);
        navEnrollments.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navEnrollments.addActionListener(this::navEnrollmentsActionPerformed);
        sidebarPanel.add(navEnrollments);
        navEnrollments.setBounds(10, 254, 190, 38);

        navAttendance.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navAttendance.setText("Attendance");
        navAttendance.setFocusPainted(false);
        navAttendance.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navAttendance.addActionListener(this::navAttendanceActionPerformed);
        sidebarPanel.add(navAttendance);
        navAttendance.setBounds(10, 294, 190, 38);

        navExaminations.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navExaminations.setText("Examinations");
        navExaminations.setFocusPainted(false);
        navExaminations.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navExaminations.addActionListener(this::navExaminationsActionPerformed);
        sidebarPanel.add(navExaminations);
        navExaminations.setBounds(10, 334, 190, 38);

        navPayments.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navPayments.setText("Payments");
        navPayments.setFocusPainted(false);
        navPayments.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navPayments.addActionListener(this::navPaymentsActionPerformed);
        sidebarPanel.add(navPayments);
        navPayments.setBounds(10, 370, 190, 38);

        navReports.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navReports.setText("Reports");
        navReports.setFocusPainted(false);
        navReports.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navReports.addActionListener(this::navReportsActionPerformed);
        sidebarPanel.add(navReports);
        navReports.setBounds(10, 410, 190, 38);

        sideDivider2.setLayout(null);
        sidebarPanel.add(sideDivider2);
        sideDivider2.setBounds(16, 622, 178, 1);

        rootPanel.add(sidebarPanel);
        sidebarPanel.setBounds(0, 0, 210, 700);

        topBarPanel.setLayout(null);

        lblPageTitle.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblPageTitle.setText("Enrollment Management");
        topBarPanel.add(lblPageTitle);
        lblPageTitle.setBounds(24, 9, 290, 24);

        lblBreadcrumb.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lblBreadcrumb.setText("Home  /  Enrollments");
        topBarPanel.add(lblBreadcrumb);
        lblBreadcrumb.setBounds(24, 33, 290, 16);

        searchBox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        searchBox.setLayout(null);

        txtGlobalSearch.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        txtGlobalSearch.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        txtGlobalSearch.setToolTipText("Search students, courses...");
        searchBox.add(txtGlobalSearch);
        txtGlobalSearch.setBounds(3, 3, 294, 30);

        topBarPanel.add(searchBox);
        searchBox.setBounds(330, 12, 300, 36);

        topDivider.setLayout(null);
        topBarPanel.add(topDivider);
        topDivider.setBounds(900, 14, 1, 32);

        rootPanel.add(topBarPanel);
        topBarPanel.setBounds(210, 0, 1050, 60);

        topBarLine.setLayout(null);
        rootPanel.add(topBarLine);
        topBarLine.setBounds(210, 60, 1050, 1);

        lblHeading.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        lblHeading.setText("Enrollment Management");
        rootPanel.add(lblHeading);
        lblHeading.setBounds(230, 72, 600, 30);

        lblSubHeading.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblSubHeading.setText("Enroll students into courses and classes");
        rootPanel.add(lblSubHeading);
        lblSubHeading.setBounds(230, 102, 600, 18);

        btnBack.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnBack.setText("Back to Dashboard");
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(this::btnBackActionPerformed);
        rootPanel.add(btnBack);
        btnBack.setBounds(1050, 78, 190, 36);

        formCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        formCard.setLayout(null);

        formHeaderTitle.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        formHeaderTitle.setText("Enrollment Information");
        formCard.add(formHeaderTitle);
        formHeaderTitle.setBounds(16, 7, 420, 20);

        formHeaderHint.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        formHeaderHint.setText("Link a student to a course and class");
        formCard.add(formHeaderHint);
        formHeaderHint.setBounds(16, 27, 420, 16);

        formHeaderLine.setLayout(null);
        formCard.add(formHeaderLine);
        formHeaderLine.setBounds(0, 48, 1010, 1);

        lblEnrollmentId.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblEnrollmentId.setText("Enrollment ID");
        formCard.add(lblEnrollmentId);
        lblEnrollmentId.setBounds(16, 60, 182, 16);

        txtEnrollmentId.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        txtEnrollmentId.setEditable(false);
        txtEnrollmentId.setText("Auto");
        txtEnrollmentId.setToolTipText("Generated automatically");
        formCard.add(txtEnrollmentId);
        txtEnrollmentId.setBounds(16, 80, 182, 32);

        lblStudentId.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblStudentId.setText("Student ID");
        formCard.add(lblStudentId);
        lblStudentId.setBounds(214, 60, 182, 16);

        txtStudentId.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        formCard.add(txtStudentId);
        txtStudentId.setBounds(214, 80, 182, 32);

        lblStudentName.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblStudentName.setText("Student Name");
        formCard.add(lblStudentName);
        lblStudentName.setBounds(412, 60, 182, 16);

        txtStudentName.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        txtStudentName.setEditable(false);
        txtStudentName.setToolTipText("Filled automatically");
        formCard.add(txtStudentName);
        txtStudentName.setBounds(412, 80, 182, 32);

        lblCourse.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblCourse.setText("Course");
        formCard.add(lblCourse);
        lblCourse.setBounds(610, 60, 182, 16);

        cmbCourse.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbCourse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Course" }));
        formCard.add(cmbCourse);
        cmbCourse.setBounds(610, 80, 182, 32);

        lblDepartment.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblDepartment.setText("Department");
        formCard.add(lblDepartment);
        lblDepartment.setBounds(808, 60, 182, 16);

        cmbDepartment.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbDepartment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Department" }));
        formCard.add(cmbDepartment);
        cmbDepartment.setBounds(808, 80, 182, 32);

        lblClass.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblClass.setText("Class");
        formCard.add(lblClass);
        lblClass.setBounds(16, 118, 182, 16);

        cmbClass.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbClass.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Class" }));
        formCard.add(cmbClass);
        cmbClass.setBounds(16, 138, 182, 32);

        lblAcademicYear.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblAcademicYear.setText("Academic Year");
        formCard.add(lblAcademicYear);
        lblAcademicYear.setBounds(214, 118, 182, 16);

        cmbAcademicYear.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbAcademicYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Year", "2025-2026", "2026-2027", "2027-2028" }));
        formCard.add(cmbAcademicYear);
        cmbAcademicYear.setBounds(214, 138, 182, 32);

        lblEnrollmentDate.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblEnrollmentDate.setText("Enrollment Date");
        formCard.add(lblEnrollmentDate);
        lblEnrollmentDate.setBounds(412, 118, 182, 16);

        txtEnrollmentDate.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        txtEnrollmentDate.setToolTipText("Format: YYYY-MM-DD");
        formCard.add(txtEnrollmentDate);
        txtEnrollmentDate.setBounds(412, 138, 182, 32);

        lblStatus.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblStatus.setText("Enrollment Status");
        formCard.add(lblStatus);
        lblStatus.setBounds(610, 118, 182, 16);

        cmbStatus.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enrolled", "Pending", "Completed", "Cancelled" }));
        formCard.add(cmbStatus);
        cmbStatus.setBounds(610, 138, 182, 32);

        formFooterLine.setLayout(null);
        formCard.add(formFooterLine);
        formFooterLine.setBounds(0, 180, 1010, 1);

        btnAdd.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnAdd.setText("New Enrollment");
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(this::btnAddActionPerformed);
        formCard.add(btnAdd);
        btnAdd.setBounds(16, 190, 160, 36);

        btnSave.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnSave.setText("Save");
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(this::btnSaveActionPerformed);
        formCard.add(btnSave);
        btnSave.setBounds(186, 190, 110, 36);

        btnUpdate.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnUpdate.setText("Update");
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        formCard.add(btnUpdate);
        btnUpdate.setBounds(306, 190, 110, 36);

        btnCancel.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnCancel.setText("Cancel");
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(this::btnCancelActionPerformed);
        formCard.add(btnCancel);
        btnCancel.setBounds(426, 190, 110, 36);

        btnClear.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnClear.setText("Clear");
        btnClear.setFocusPainted(false);
        btnClear.addActionListener(this::btnClearActionPerformed);
        formCard.add(btnClear);
        btnClear.setBounds(546, 190, 110, 36);

        rootPanel.add(formCard);
        formCard.setBounds(230, 130, 1010, 238);

        tableCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tableCard.setLayout(null);

        tableHeaderTitle.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        tableHeaderTitle.setText("Enrollment Records");
        tableCard.add(tableHeaderTitle);
        tableHeaderTitle.setBounds(16, 7, 420, 20);

        tableHeaderHint.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        tableHeaderHint.setText("All student enrollments");
        tableCard.add(tableHeaderHint);
        tableHeaderHint.setBounds(16, 27, 420, 16);

        tableHeaderLine.setLayout(null);
        tableCard.add(tableHeaderLine);
        tableHeaderLine.setBounds(0, 48, 1010, 1);

        tableSearchBox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tableSearchBox.setLayout(null);

        txtSearch.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        txtSearch.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        txtSearch.setToolTipText("Type a keyword to search records");
        tableSearchBox.add(txtSearch);
        txtSearch.setBounds(3, 2, 254, 30);

        tableCard.add(tableSearchBox);
        tableSearchBox.setBounds(494, 7, 260, 34);

        btnSearch.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnSearch.setText("Search");
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        tableCard.add(btnSearch);
        btnSearch.setBounds(764, 7, 110, 34);

        btnRefresh.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnRefresh.setText("Refresh");
        btnRefresh.setFocusPainted(false);
        btnRefresh.addActionListener(this::btnRefreshActionPerformed);
        tableCard.add(btnRefresh);
        btnRefresh.setBounds(884, 7, 110, 34);

        scrollRecords.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        tblRecords.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        tblRecords.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Enrollment ID", "Student ID", "Student Name", "Course", "Department", "Class", "Academic Year", "Enrollment Date", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblRecords.setFillsViewportHeight(true);
        tblRecords.setRowHeight(30);
        scrollRecords.setViewportView(tblRecords);

        tableCard.add(scrollRecords);
        scrollRecords.setBounds(16, 60, 978, 224);

        rootPanel.add(tableCard);
        tableCard.setBounds(230, 380, 1010, 300);

        getContentPane().add(rootPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void navDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navDashboardActionPerformed
        openPage(new DashboardForm());
    }//GEN-LAST:event_navDashboardActionPerformed

    private void navStudentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navStudentsActionPerformed
        openPage(new StudentForm());
    }//GEN-LAST:event_navStudentsActionPerformed

    private void navCoursesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navCoursesActionPerformed
        openPage(new CourseForm());
    }//GEN-LAST:event_navCoursesActionPerformed

    private void navClassesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navClassesActionPerformed
        openPage(new ClassForm());
    }//GEN-LAST:event_navClassesActionPerformed

    private void navEnrollmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navEnrollmentsActionPerformed
    }//GEN-LAST:event_navEnrollmentsActionPerformed

    private void navAttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navAttendanceActionPerformed
        openPage(new AttendanceForm());
    }//GEN-LAST:event_navAttendanceActionPerformed

    private void navExaminationsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navExaminationsActionPerformed
        openPage(new ExaminationForm());
    }//GEN-LAST:event_navExaminationsActionPerformed

    private void navPaymentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navPaymentsActionPerformed
        openPage(new PaymentForm());
    }//GEN-LAST:event_navPaymentsActionPerformed

    private void navReportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navReportsActionPerformed
        openPage(new ReportsForm());
    }//GEN-LAST:event_navReportsActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        openPage(new DashboardForm());
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        saveNewRecord();
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        if (selectedId() == null) {
            saveNewRecord();
        } else {
            updateRecord();
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        updateRecord();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        cancelEnrollment();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearForm();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        DBHelper.filterTable(tblRecords, txtSearch.getText());
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        txtSearch.setText("");
        DBHelper.filterTable(tblRecords, "");
        loadComboBoxes();
        loadRecords();
        clearForm();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void loadComboBoxes() {
        try {
            DBHelper.loadCombo(cmbCourse, "Select Course",
                                "sp_combo_courses");
            DBHelper.loadCombo(cmbDepartment, "Select Department",
                                "sp_combo_departments");
            DBHelper.loadCombo(cmbClass, "Select Class",
                                "sp_combo_classes");
            DBHelper.loadCombo(cmbAcademicYear, "Select Year",
                                "sp_combo_years");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void loadRecords() {
        try {
            DBHelper.loadTable(tblRecords, "sp_enrollment_list");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private Object[] readForm() {
        Integer studentId = readStudentId();
        Integer courseId = DBHelper.comboId(cmbCourse);
        if (courseId == null) {
            throw new IllegalArgumentException("Course is required.");
        }
        Integer classId = DBHelper.comboId(cmbClass);
        Integer academicYear = DBHelper.comboId(cmbAcademicYear);
        if (academicYear == null) {
            throw new IllegalArgumentException("Academic Year is required.");
        }
        java.sql.Date enrollmentDate = DBHelper.toDate(txtEnrollmentDate.getText(), "Enrollment Date");
        if (enrollmentDate == null) {
            throw new IllegalArgumentException("Enrollment Date is required.");
        }
        String status = DBHelper.comboText(cmbStatus);
        if (status == null) {
            throw new IllegalArgumentException("Enrollment Status is required.");
        }
        return new Object[]{studentId, courseId, classId, academicYear, enrollmentDate, status};
    }

    private void saveNewRecord() {
        try {
            int newId = DBHelper.insert("sp_enrollment_add",
                    readForm());

            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Enrollment saved successfully. ID: " + newId);
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void updateRecord() {
        Integer id = selectedId();
        if (id == null) {
            DBHelper.showMessage(this, "Please select a enrollment in the table first.");
            return;
        }
        try {
            Object[] values = readForm();
            Object[] params = java.util.Arrays.copyOf(values, values.length + 1);
            params[values.length] = id;
            DBHelper.execute("sp_enrollment_update",
                    params);
            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Enrollment updated successfully.");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void deleteRecord() {
        Integer id = selectedId();
        if (id == null) {
            DBHelper.showMessage(this, "Please select a enrollment in the table first.");
            return;
        }
        if (!DBHelper.confirm(this, "Delete enrollment " + id + "? This cannot be undone.")) {
            return;
        }
        try {
            DBHelper.execute("sp_enrollment_delete", id);
            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Enrollment deleted.");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private Integer selectedId() {
        String text = txtEnrollmentId.getText().trim();
        if (text.isEmpty() || text.equals("Auto")) {
            return null;
        }
        return Integer.valueOf(text);
    }

    private void showSelectedRecord() {
        Object id = DBHelper.selectedValue(tblRecords, 0);
        if (id == null) {
            return;
        }
        try {
            Object[] row = DBHelper.getRow("sp_enrollment_get", id);
            if (row == null) {
                return;
            }
            txtEnrollmentId.setText(id.toString());
            txtStudentId.setText(text(row[0]));
            lookupStudentName();
            DBHelper.selectComboId(cmbCourse, row[1]);
            DBHelper.selectComboId(cmbDepartment, row[2]);
            DBHelper.selectComboId(cmbClass, row[3]);
            DBHelper.selectComboId(cmbAcademicYear, row[4]);
            txtEnrollmentDate.setText(text(row[5]));
            DBHelper.selectComboText(cmbStatus, row[6]);
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void clearForm() {
        txtEnrollmentId.setText("Auto");
        txtStudentId.setText("");
        txtStudentName.setText("");
        if (cmbCourse.getItemCount() > 0) {
            cmbCourse.setSelectedIndex(0);
        }
        if (cmbDepartment.getItemCount() > 0) {
            cmbDepartment.setSelectedIndex(0);
        }
        if (cmbClass.getItemCount() > 0) {
            cmbClass.setSelectedIndex(0);
        }
        if (cmbAcademicYear.getItemCount() > 0) {
            cmbAcademicYear.setSelectedIndex(0);
        }
        txtEnrollmentDate.setText(java.time.LocalDate.now().toString());
        cmbStatus.setSelectedIndex(0);
        tblRecords.clearSelection();
    }

    private static String text(Object value) {
        return value == null ? "" : value.toString();
    }

    private void lookupStudentName() {
        txtStudentName.setText("");
        String id = txtStudentId.getText().trim();
        if (id.isEmpty()) {
            return;
        }
        try {
            Object name = DBHelper.getValue(
                    "sp_student_name", Integer.valueOf(id));
            txtStudentName.setText(name == null ? "Student not found" : name.toString());
        } catch (NumberFormatException ex) {
            txtStudentName.setText("Student ID must be a number");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private Integer readStudentId() {
        String id = txtStudentId.getText().trim();
        if (id.isEmpty()) {
            throw new IllegalArgumentException("Student ID is required.");
        }
        try {
            return Integer.valueOf(id);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Student ID must be a number.");
        }
    }

    private void cancelEnrollment() {
        Integer id = selectedId();
        if (id == null) {
            DBHelper.showMessage(this, "Please select an enrollment in the table first.");
            return;
        }
        if (!DBHelper.confirm(this, "Cancel enrollment " + id + "?")) {
            return;
        }
        try {
            DBHelper.execute("sp_enrollment_cancel", id);
            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Enrollment cancelled.");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void openPage(javax.swing.JFrame page) {
        page.setVisible(true);
        dispose();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        UITheme.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new EnrollmentForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbAcademicYear;
    private javax.swing.JComboBox<String> cmbClass;
    private javax.swing.JComboBox<String> cmbCourse;
    private javax.swing.JComboBox<String> cmbDepartment;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JPanel formCard;
    private javax.swing.JPanel formFooterLine;
    private javax.swing.JLabel formHeaderHint;
    private javax.swing.JPanel formHeaderLine;
    private javax.swing.JLabel formHeaderTitle;
    private javax.swing.JLabel lblAcademicYear;
    private javax.swing.JLabel lblBreadcrumb;
    private javax.swing.JLabel lblClass;
    private javax.swing.JLabel lblCourse;
    private javax.swing.JLabel lblDepartment;
    private javax.swing.JLabel lblEnrollmentDate;
    private javax.swing.JLabel lblEnrollmentId;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblMenuHeader;
    private javax.swing.JLabel lblPageTitle;
    private javax.swing.JLabel lblSideAppName;
    private javax.swing.JLabel lblSideAppSub;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblStudentId;
    private javax.swing.JLabel lblStudentName;
    private javax.swing.JLabel lblSubHeading;
    private javax.swing.JButton navAttendance;
    private javax.swing.JButton navClasses;
    private javax.swing.JButton navCourses;
    private javax.swing.JButton navDashboard;
    private javax.swing.JButton navEnrollments;
    private javax.swing.JButton navExaminations;
    private javax.swing.JButton navPayments;
    private javax.swing.JButton navReports;
    private javax.swing.JButton navStudents;
    private javax.swing.JPanel rootPanel;
    private javax.swing.JScrollPane scrollRecords;
    private javax.swing.JPanel searchBox;
    private javax.swing.JPanel sideDivider;
    private javax.swing.JPanel sideDivider2;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JPanel tableCard;
    private javax.swing.JLabel tableHeaderHint;
    private javax.swing.JPanel tableHeaderLine;
    private javax.swing.JLabel tableHeaderTitle;
    private javax.swing.JPanel tableSearchBox;
    private javax.swing.JTable tblRecords;
    private javax.swing.JPanel topBarLine;
    private javax.swing.JPanel topBarPanel;
    private javax.swing.JPanel topDivider;
    private javax.swing.JTextField txtEnrollmentDate;
    private javax.swing.JTextField txtEnrollmentId;
    private javax.swing.JTextField txtGlobalSearch;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtStudentId;
    private javax.swing.JTextField txtStudentName;
    // End of variables declaration//GEN-END:variables
}
