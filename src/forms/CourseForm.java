package forms;

import database.DBHelper;
import models.UITheme;

public class CourseForm extends javax.swing.JFrame {
    public CourseForm() {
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
        topDivider = new javax.swing.JPanel();
        lblUserRole = new javax.swing.JLabel();
        topBarLine = new javax.swing.JPanel();
        lblHeading = new javax.swing.JLabel();
        lblSubHeading = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        formCard = new javax.swing.JPanel();
        formHeaderTitle = new javax.swing.JLabel();
        formHeaderHint = new javax.swing.JLabel();
        formHeaderLine = new javax.swing.JPanel();
        lblCourseId = new javax.swing.JLabel();
        txtCourseId = new javax.swing.JTextField();
        lblCourseName = new javax.swing.JLabel();
        txtCourseName = new javax.swing.JTextField();
        lblCourseCode = new javax.swing.JLabel();
        txtCourseCode = new javax.swing.JTextField();
        lblDuration = new javax.swing.JLabel();
        cmbDuration = new javax.swing.JComboBox<>();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblDescription = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextField();
        formFooterLine = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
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
        setTitle("Course Management - Student Management System");
        setResizable(false);

        rootPanel.setPreferredSize(new java.awt.Dimension(1260, 700));
        rootPanel.setLayout(null);

        sidebarPanel.setLayout(null);

        lblSideAppName.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        lblSideAppName.setText("Student Management");
        sidebarPanel.add(lblSideAppName);
        lblSideAppName.setBounds(18, 14, 180, 18);

        lblSideAppSub.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lblSideAppSub.setText("University Admin Portal");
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

        navCourses.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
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
        lblPageTitle.setText("Course Management");
        topBarPanel.add(lblPageTitle);
        lblPageTitle.setBounds(24, 9, 290, 24);

        lblBreadcrumb.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lblBreadcrumb.setText("Home  /  Courses");
        topBarPanel.add(lblBreadcrumb);
        lblBreadcrumb.setBounds(24, 33, 290, 16);

        topDivider.setLayout(null);
        topBarPanel.add(topDivider);
        topDivider.setBounds(900, 14, 1, 32);

        lblUserRole.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        topBarPanel.add(lblUserRole);
        lblUserRole.setBounds(924, 30, 110, 16);

        rootPanel.add(topBarPanel);
        topBarPanel.setBounds(210, 0, 1050, 60);

        topBarLine.setLayout(null);
        rootPanel.add(topBarLine);
        topBarLine.setBounds(210, 60, 1050, 1);

        lblHeading.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        lblHeading.setText("Course Management");
        rootPanel.add(lblHeading);
        lblHeading.setBounds(230, 72, 600, 30);

        lblSubHeading.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblSubHeading.setText("Create and organise the courses offered");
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
        formHeaderTitle.setText("Course Information");
        formCard.add(formHeaderTitle);
        formHeaderTitle.setBounds(16, 7, 420, 20);

        formHeaderHint.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        formHeaderHint.setText("Course details");
        formCard.add(formHeaderHint);
        formHeaderHint.setBounds(16, 27, 420, 16);

        formHeaderLine.setLayout(null);
        formCard.add(formHeaderLine);
        formHeaderLine.setBounds(0, 48, 1010, 1);

        lblCourseId.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblCourseId.setText("Course ID");
        formCard.add(lblCourseId);
        lblCourseId.setBounds(16, 60, 182, 16);

        txtCourseId.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        txtCourseId.setEditable(false);
        txtCourseId.setText("Auto");
        txtCourseId.setToolTipText("Generated automatically");
        formCard.add(txtCourseId);
        txtCourseId.setBounds(16, 80, 182, 32);

        lblCourseName.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblCourseName.setText("Course Name");
        formCard.add(lblCourseName);
        lblCourseName.setBounds(214, 60, 182, 16);

        txtCourseName.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        formCard.add(txtCourseName);
        txtCourseName.setBounds(214, 80, 182, 32);

        lblCourseCode.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblCourseCode.setText("Course Code");
        formCard.add(lblCourseCode);
        lblCourseCode.setBounds(412, 60, 182, 16);

        txtCourseCode.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        formCard.add(txtCourseCode);
        txtCourseCode.setBounds(412, 80, 182, 32);

        lblDuration.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblDuration.setText("Duration");
        formCard.add(lblDuration);
        lblDuration.setBounds(610, 60, 182, 16);

        cmbDuration.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbDuration.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Duration", "1 Semester", "1 Year", "2 Years", "3 Years", "4 Years" }));
        formCard.add(cmbDuration);
        cmbDuration.setBounds(610, 80, 182, 32);

        lblStatus.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblStatus.setText("Status");
        formCard.add(lblStatus);
        lblStatus.setBounds(808, 60, 182, 16);

        cmbStatus.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Active", "Inactive" }));
        formCard.add(cmbStatus);
        cmbStatus.setBounds(808, 80, 182, 32);

        lblDescription.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblDescription.setText("Course Description");
        formCard.add(lblDescription);
        lblDescription.setBounds(16, 118, 974, 16);

        txtDescription.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        formCard.add(txtDescription);
        txtDescription.setBounds(16, 138, 974, 32);

        formFooterLine.setLayout(null);
        formCard.add(formFooterLine);
        formFooterLine.setBounds(0, 180, 1010, 1);

        btnAdd.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnAdd.setText("Add Course");
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(this::btnAddActionPerformed);
        formCard.add(btnAdd);
        btnAdd.setBounds(16, 190, 140, 36);

        btnSave.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnSave.setText("Save");
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(this::btnSaveActionPerformed);
        formCard.add(btnSave);
        btnSave.setBounds(166, 190, 110, 36);

        btnUpdate.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnUpdate.setText("Update");
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        formCard.add(btnUpdate);
        btnUpdate.setBounds(286, 190, 110, 36);

        btnDelete.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnDelete.setText("Delete");
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        formCard.add(btnDelete);
        btnDelete.setBounds(406, 190, 110, 36);

        btnClear.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnClear.setText("Clear");
        btnClear.setFocusPainted(false);
        btnClear.addActionListener(this::btnClearActionPerformed);
        formCard.add(btnClear);
        btnClear.setBounds(526, 190, 110, 36);

        rootPanel.add(formCard);
        formCard.setBounds(230, 130, 1010, 238);

        tableCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tableCard.setLayout(null);

        tableHeaderTitle.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        tableHeaderTitle.setText("Course Records");
        tableCard.add(tableHeaderTitle);
        tableHeaderTitle.setBounds(16, 7, 420, 20);

        tableHeaderHint.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        tableHeaderHint.setText("All available courses");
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
                "Course ID", "Course Code", "Course Name", "Duration", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblRecords.setFillsViewportHeight(true);
        tblRecords.setRowHeight(30);
        scrollRecords.setViewportView(tblRecords);

        tableCard.add(scrollRecords);
        scrollRecords.setBounds(10, 60, 978, 224);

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
        
    }//GEN-LAST:event_navCoursesActionPerformed

    private void navClassesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navClassesActionPerformed
        openPage(new ClassForm());
    }//GEN-LAST:event_navClassesActionPerformed

    private void navEnrollmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_navEnrollmentsActionPerformed
        openPage(new EnrollmentForm());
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

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        deleteRecord();
    }//GEN-LAST:event_btnDeleteActionPerformed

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
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void loadRecords() {
        try {
            DBHelper.loadTable(tblRecords, "sp_course_list");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private Object[] readForm() {
        String courseName = DBHelper.textOrNull(txtCourseName.getText());
        if (courseName == null) {
            throw new IllegalArgumentException("Course Name is required.");
        }
        String courseCode = DBHelper.textOrNull(txtCourseCode.getText());
        if (courseCode == null) {
            throw new IllegalArgumentException("Course Code is required.");
        }
        String duration = DBHelper.comboText(cmbDuration);
        String status = DBHelper.comboText(cmbStatus);
        if (status == null) {
            throw new IllegalArgumentException("Status is required.");
        }
        String description = DBHelper.textOrNull(txtDescription.getText());
        return new Object[]{courseName, courseCode, duration, status, description};
    }

    private void saveNewRecord() {
        try {
            int newId = DBHelper.insert("sp_course_add",
                    readForm());

            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Course saved successfully. ID: " + newId);
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void updateRecord() {
        Integer id = selectedId();
        if (id == null) {
            DBHelper.showMessage(this, "Please select a course in the table first.");
            return;
        }
        try {
            Object[] values = readForm();
            Object[] params = java.util.Arrays.copyOf(values, values.length + 1);
            params[values.length] = id;
            DBHelper.execute("sp_course_update",
                    params);
            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Course updated successfully.");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void deleteRecord() {
        Integer id = selectedId();
        if (id == null) {
            DBHelper.showMessage(this, "Please select a course in the table first.");
            return;
        }
        if (!DBHelper.confirm(this, "Delete course " + id + "? This cannot be undone.")) {
            return;
        }
        try {
            DBHelper.execute("sp_course_delete", id);
            loadRecords();
            clearForm();
            DBHelper.showMessage(this, "Course deleted.");
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private Integer selectedId() {
        String text = txtCourseId.getText().trim();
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
            Object[] row = DBHelper.getRow("sp_course_get", id);
            if (row == null) {
                return;
            }
            txtCourseId.setText(id.toString());
            txtCourseName.setText(text(row[0]));
            txtCourseCode.setText(text(row[1]));
            DBHelper.selectComboText(cmbDuration, row[2]);
            DBHelper.selectComboText(cmbStatus, row[3]);
            txtDescription.setText(text(row[4]));
        } catch (Exception ex) {
            DBHelper.showError(this, ex);
        }
    }

    private void clearForm() {
        txtCourseId.setText("Auto");
        txtCourseName.setText("");
        txtCourseCode.setText("");
        cmbDuration.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        txtDescription.setText("");
        tblRecords.clearSelection();
    }

    private static String text(Object value) {
        return value == null ? "" : value.toString();
    }

    private void openPage(javax.swing.JFrame page) {
        page.setVisible(true);
        dispose();
    }

    public static void main(String args[]) {
        UITheme.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new CourseForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbDuration;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JPanel formCard;
    private javax.swing.JPanel formFooterLine;
    private javax.swing.JLabel formHeaderHint;
    private javax.swing.JPanel formHeaderLine;
    private javax.swing.JLabel formHeaderTitle;
    private javax.swing.JLabel lblBreadcrumb;
    private javax.swing.JLabel lblCourseCode;
    private javax.swing.JLabel lblCourseId;
    private javax.swing.JLabel lblCourseName;
    private javax.swing.JLabel lblDescription;
    private javax.swing.JLabel lblDuration;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblMenuHeader;
    private javax.swing.JLabel lblPageTitle;
    private javax.swing.JLabel lblSideAppName;
    private javax.swing.JLabel lblSideAppSub;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblSubHeading;
    private javax.swing.JLabel lblUserRole;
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
    private javax.swing.JTextField txtCourseCode;
    private javax.swing.JTextField txtCourseId;
    private javax.swing.JTextField txtCourseName;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
