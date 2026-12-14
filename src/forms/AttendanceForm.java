package forms;

import database.DBHelper;
import models.UITheme;

public class AttendanceForm extends javax.swing.JFrame {
    public AttendanceForm() {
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
        UITheme.showCurrentDate(lblCurrentDate);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        groupAttendanceStatus = new javax.swing.ButtonGroup();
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
        lblCurrentDate = new javax.swing.JLabel();
        topDivider = new javax.swing.JPanel();
        topBarLine = new javax.swing.JPanel();
        lblHeading = new javax.swing.JLabel();
        lblSubHeading = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        formCard = new javax.swing.JPanel();
        formHeaderTitle = new javax.swing.JLabel();
        formHeaderHint = new javax.swing.JLabel();
        formHeaderLine = new javax.swing.JPanel();
        lblAttendanceId = new javax.swing.JLabel();
        txtAttendanceId = new javax.swing.JTextField();
        lblStudentId = new javax.swing.JLabel();
        txtStudentId = new javax.swing.JTextField();
        lblStudentName = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        lblCourse = new javax.swing.JLabel();
        cmbCourse = new javax.swing.JComboBox<>();
        lblClass = new javax.swing.JLabel();
        cmbClass = new javax.swing.JComboBox<>();
        lblDate = new javax.swing.JLabel();
        txtDate = new javax.swing.JTextField();
        lblAttendanceStatus = new javax.swing.JLabel();
        rbPresent = new javax.swing.JRadioButton();
        rbAbsent = new javax.swing.JRadioButton();
        rbLate = new javax.swing.JRadioButton();
        rbExcused = new javax.swing.JRadioButton();
        formFooterLine = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        lblFormNote = new javax.swing.JLabel();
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
        setTitle("Attendance Management - Student Management System");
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

        navEnrollments.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navEnrollments.setText("Enrollments");
        navEnrollments.setFocusPainted(false);
        navEnrollments.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navEnrollments.addActionListener(this::navEnrollmentsActionPerformed);
        sidebarPanel.add(navEnrollments);
        navEnrollments.setBounds(10, 254, 190, 38);

        navAttendance.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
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
        navPayments.setBounds(10, 380, 190, 38);

        navReports.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        navReports.setText("Reports");
        navReports.setFocusPainted(false);
        navReports.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        navReports.addActionListener(this::navReportsActionPerformed);
        sidebarPanel.add(navReports);
        navReports.setBounds(10, 430, 190, 38);

        sideDivider2.setLayout(null);
        sidebarPanel.add(sideDivider2);
        sideDivider2.setBounds(16, 622, 178, 1);

        rootPanel.add(sidebarPanel);
        sidebarPanel.setBounds(0, 0, 210, 700);

        topBarPanel.setLayout(null);

        lblPageTitle.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblPageTitle.setText("Attendance Management");
        topBarPanel.add(lblPageTitle);
        lblPageTitle.setBounds(24, 9, 290, 24);

        lblBreadcrumb.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lblBreadcrumb.setText("Home  /  Attendance");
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

        lblCurrentDate.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblCurrentDate.setText("Monday, 08 December 2026");
        topBarPanel.add(lblCurrentDate);
        lblCurrentDate.setBounds(650, 20, 200, 20);

        topDivider.setLayout(null);
        topBarPanel.add(topDivider);
        topDivider.setBounds(900, 14, 1, 32);

        rootPanel.add(topBarPanel);
        topBarPanel.setBounds(210, 0, 1050, 60);

        topBarLine.setLayout(null);
        rootPanel.add(topBarLine);
        topBarLine.setBounds(210, 60, 1050, 1);

        lblHeading.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        lblHeading.setText("Attendance Management");
        rootPanel.add(lblHeading);
        lblHeading.setBounds(230, 72, 600, 30);

        lblSubHeading.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblSubHeading.setText("Record daily student attendance");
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
        formHeaderTitle.setText("Attendance Information");
        formCard.add(formHeaderTitle);
        formHeaderTitle.setBounds(16, 7, 420, 20);

        formHeaderHint.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        formHeaderHint.setText("Select a student, class and date");
        formCard.add(formHeaderHint);
        formHeaderHint.setBounds(16, 27, 420, 16);

        formHeaderLine.setLayout(null);
        formCard.add(formHeaderLine);
        formHeaderLine.setBounds(0, 48, 1010, 1);

        lblAttendanceId.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblAttendanceId.setText("Attendance ID");
        formCard.add(lblAttendanceId);
        lblAttendanceId.setBounds(16, 60, 182, 16);

        txtAttendanceId.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        txtAttendanceId.setEditable(false);
        txtAttendanceId.setText("Auto");
        txtAttendanceId.setToolTipText("Generated automatically");
        formCard.add(txtAttendanceId);
        txtAttendanceId.setBounds(16, 80, 182, 32);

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

        lblClass.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblClass.setText("Class");
        formCard.add(lblClass);
        lblClass.setBounds(808, 60, 182, 16);

        cmbClass.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbClass.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Class" }));
        formCard.add(cmbClass);
        cmbClass.setBounds(808, 80, 182, 32);

        lblDate.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblDate.setText("Date");
        formCard.add(lblDate);
        lblDate.setBounds(16, 118, 182, 16);

        txtDate.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        txtDate.setToolTipText("Format: YYYY-MM-DD");
        formCard.add(txtDate);
        txtDate.setBounds(16, 138, 182, 32);

        lblAttendanceStatus.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblAttendanceStatus.setText("Attendance Status");
        formCard.add(lblAttendanceStatus);
        lblAttendanceStatus.setBounds(214, 118, 578, 16);

        groupAttendanceStatus.add(rbPresent);
        rbPresent.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        rbPresent.setSelected(true);
        rbPresent.setText("Present");
        rbPresent.setFocusPainted(false);
        formCard.add(rbPresent);
        rbPresent.setBounds(214, 140, 144, 28);

        groupAttendanceStatus.add(rbAbsent);
        rbAbsent.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        rbAbsent.setText("Absent");
        rbAbsent.setFocusPainted(false);
        formCard.add(rbAbsent);
        rbAbsent.setBounds(358, 140, 144, 28);

        groupAttendanceStatus.add(rbLate);
        rbLate.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        rbLate.setText("Late");
        rbLate.setFocusPainted(false);
        formCard.add(rbLate);
        rbLate.setBounds(502, 140, 144, 28);

        groupAttendanceStatus.add(rbExcused);
        rbExcused.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        rbExcused.setText("Excused");
        rbExcused.setFocusPainted(false);
        formCard.add(rbExcused);
        rbExcused.setBounds(646, 140, 144, 28);

        formFooterLine.setLayout(null);
        formCard.add(formFooterLine);
        formFooterLine.setBounds(0, 180, 1010, 1);

        btnAdd.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnAdd.setText("Mark Attendance");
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

        btnClear.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnClear.setText("Clear");
        btnClear.setFocusPainted(false);
        btnClear.addActionListener(this::btnClearActionPerformed);
        formCard.add(btnClear);
        btnClear.setBounds(426, 190, 110, 36);

        lblFormNote.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lblFormNote.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblFormNote.setText("Fields marked Auto are generated by the system.");
        formCard.add(lblFormNote);
        lblFormNote.setBounds(674, 200, 320, 16);

        rootPanel.add(formCard);
        formCard.setBounds(230, 130, 1010, 238);

        tableCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tableCard.setLayout(null);

        tableHeaderTitle.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        tableHeaderTitle.setText("Attendance Records");
        tableCard.add(tableHeaderTitle);
        tableHeaderTitle.setBounds(16, 7, 420, 20);

        tableHeaderHint.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        tableHeaderHint.setText("Attendance history");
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
                "Attendance ID", "Student ID", "Student Name", "Course", "Class", "Date", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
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
        openPage(new EnrollmentForm());
    }//GEN-LAST:event_navEnrollmentsActionPerformed

    private void navAttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navAttendanceActionPerformed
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
            DBHelper.loadCombo(cmbClass, "Select Class",
                                "sp_combo_classes");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void loadRecords() {
        try {
            DBHelper.loadTable(tblRecords, "sp_attendance_list");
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
        if (classId == null) {
            throw new IllegalArgumentException("Class is required.");
        }
        java.sql.Date date = DBHelper.toDate(txtDate.getText(), "Date");
        if (date == null) {
            throw new IllegalArgumentException("Date is required.");
        }
        String status = rbPresent.isSelected() ? "Present" : rbAbsent.isSelected() ? "Absent" : rbLate.isSelected() ? "Late" : "Excused";
        return new Object[]{studentId, courseId, classId, date, status};
    }

    private void saveNewRecord() {
        try {
            int newId = DBHelper.insert("sp_attendance_add",
                    readForm());

            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Attendance saved successfully. ID: " + newId);
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void updateRecord() {
        Integer id = selectedId();
        if (id == null) {
            DBHelper.showMessage(this, "Please select a attendance in the table first.");
            return;
        }
        try {
            Object[] values = readForm();
            Object[] params = java.util.Arrays.copyOf(values, values.length + 1);
            params[values.length] = id;
            DBHelper.execute("sp_attendance_update",
                    params);
            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Attendance updated successfully.");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void deleteRecord() {
        Integer id = selectedId();
        if (id == null) {
            DBHelper.showMessage(this, "Please select a attendance in the table first.");
            return;
        }
        if (!DBHelper.confirm(this, "Delete attendance " + id + "? This cannot be undone.")) {
            return;
        }
        try {
            DBHelper.execute("sp_attendance_delete", id);
            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Attendance deleted.");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private Integer selectedId() {
        String text = txtAttendanceId.getText().trim();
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
            Object[] row = DBHelper.getRow("sp_attendance_get", id);
            if (row == null) {
                return;
            }
            txtAttendanceId.setText(id.toString());
            txtStudentId.setText(text(row[0]));
            lookupStudentName();
            DBHelper.selectComboId(cmbCourse, row[1]);
            DBHelper.selectComboId(cmbClass, row[2]);
            txtDate.setText(text(row[3]));
            String status = text(row[4]);
            rbPresent.setSelected(status.equals("Present"));
            rbAbsent.setSelected(status.equals("Absent"));
            rbLate.setSelected(status.equals("Late"));
            rbExcused.setSelected(status.equals("Excused"));
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void clearForm() {
        txtAttendanceId.setText("Auto");
        txtStudentId.setText("");
        txtStudentName.setText("");
        if (cmbCourse.getItemCount() > 0) {
            cmbCourse.setSelectedIndex(0);
        }
        if (cmbClass.getItemCount() > 0) {
            cmbClass.setSelectedIndex(0);
        }
        txtDate.setText(java.time.LocalDate.now().toString());
        rbPresent.setSelected(true);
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

    private void openPage(javax.swing.JFrame page) {
        page.setVisible(true);
        dispose();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        UITheme.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new AttendanceForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbClass;
    private javax.swing.JComboBox<String> cmbCourse;
    private javax.swing.JPanel formCard;
    private javax.swing.JPanel formFooterLine;
    private javax.swing.JLabel formHeaderHint;
    private javax.swing.JPanel formHeaderLine;
    private javax.swing.JLabel formHeaderTitle;
    private javax.swing.ButtonGroup groupAttendanceStatus;
    private javax.swing.JLabel lblAttendanceId;
    private javax.swing.JLabel lblAttendanceStatus;
    private javax.swing.JLabel lblBreadcrumb;
    private javax.swing.JLabel lblClass;
    private javax.swing.JLabel lblCourse;
    private javax.swing.JLabel lblCurrentDate;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblFormNote;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblMenuHeader;
    private javax.swing.JLabel lblPageTitle;
    private javax.swing.JLabel lblSideAppName;
    private javax.swing.JLabel lblSideAppSub;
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
    private javax.swing.JRadioButton rbAbsent;
    private javax.swing.JRadioButton rbExcused;
    private javax.swing.JRadioButton rbLate;
    private javax.swing.JRadioButton rbPresent;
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
    private javax.swing.JTextField txtAttendanceId;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextField txtGlobalSearch;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtStudentId;
    private javax.swing.JTextField txtStudentName;
    // End of variables declaration//GEN-END:variables
}
