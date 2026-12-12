import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class ResearchConnectGUI extends JFrame {
    private final List<Student> students = new ArrayList<Student>();
    private final List<Faculty> faculty = new ArrayList<Faculty>();
    private final DefaultTableModel resultsModel = new DefaultTableModel(
            new Object[]{"Type", "ID", "Name", "Department / Major", "Research interest", "Score (%)", "Explanation"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable results = new JTable(resultsModel);
    private final JLabel status = new JLabel(" Ready");

    private final JTextField studentId = new JTextField(8);
    private final JTextField studentFirst = new JTextField(10);
    private final JTextField studentLast = new JTextField(10);
    private final JTextField studentMajor = new JTextField(12);
    private final JTextField studentInterest = new JTextField(15);
    private final JTextField studentKeywords = new JTextField(18);
    private final JTextField studentStart = new JTextField("9:00 AM", 8);
    private final JTextField studentEnd = new JTextField("12:00 PM", 8);
    private final JTextField mentorSearchId = new JTextField(8);

    private final JTextField facultyId = new JTextField(8);
    private final JTextField facultyFirst = new JTextField(10);
    private final JTextField facultyLast = new JTextField(10);
    private final JTextField facultyDepartment = new JTextField(12);
    private final JTextField facultyInterest = new JTextField(15);
    private final JTextField facultyKeywords = new JTextField(18);
    private final JTextField facultyStart = new JTextField("9:00 AM", 8);
    private final JTextField facultyEnd = new JTextField("12:00 PM", 8);
    private final JTextField collaboratorId = new JTextField(8);

    public ResearchConnectGUI() {
        super("ResearchConnect | Research Matching");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1050, 680));
        setLocationRelativeTo(null);
        loadData();
        buildInterface();
    }

    private void loadData() {
        try {
            PersonBuilder builder = new PersonBuilder();
            for (Person p : builder.PersonList("src/StudentData.xlsx", true))
                if (p instanceof Student) students.add((Student)p);
            for (Person p : builder.PersonList("src/FacultyData.xlsx", false))
                if (p instanceof Faculty) faculty.add((Faculty)p);
            status.setText(" Loaded " + students.size() + " students and " + faculty.size() + " faculty members");
        } catch (Exception ex) {
            status.setText(" Excel data not loaded. You can still add records. (" + ex.getMessage() + ")");
        }
    }

    private void buildInterface() {
        setLayout(new BorderLayout(10, 10));
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25, 48, 78));
        header.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        JLabel title = new JLabel("ResearchConnect");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        JLabel subtitle = new JLabel("Find meaningful research connections");
        subtitle.setForeground(new Color(220, 230, 242));
        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Student", studentPanel());
        tabs.addTab("Faculty", facultyPanel());
        tabs.addTab("Administrator", adminPanel());
        add(tabs, BorderLayout.CENTER);

        results.setRowHeight(25);
        results.setAutoCreateRowSorter(true);
        JScrollPane resultScroll = new JScrollPane(results);
        resultScroll.setBorder(BorderFactory.createTitledBorder("Results and explanations"));
        resultScroll.setPreferredSize(new Dimension(900, 220));
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(resultScroll, BorderLayout.CENTER);
        status.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        bottom.add(status, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
    }

    private JPanel studentPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Student information"));
        GridBagConstraints c = constraints();
        addField(form, c, 0, "Student ID", studentId);
        addField(form, c, 1, "First name", studentFirst);
        addField(form, c, 2, "Last name", studentLast);
        addField(form, c, 3, "Major / department", studentMajor);
        addField(form, c, 4, "Primary research interest", studentInterest);
        addField(form, c, 5, "Keywords (comma separated)", studentKeywords);
        addField(form, c, 6, "Availability start", studentStart);
        addField(form, c, 7, "Availability end", studentEnd);
        JButton add = new JButton("Add student");
        add.addActionListener(e -> addStudent());
        JButton load = new JButton("Load student by ID");
        load.addActionListener(e -> loadStudentForEdit());
        JButton update = new JButton("Save student changes");
        update.addActionListener(e -> updateStudent());
        JPanel studentActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        studentActions.add(add);
        studentActions.add(load);
        studentActions.add(update);
        c.gridx = 1; c.gridy = 8; c.gridwidth = 2; form.add(studentActions, c);

        JPanel search = new JPanel(new FlowLayout(FlowLayout.LEFT));
        search.setBorder(BorderFactory.createTitledBorder("Find recommended faculty mentors"));
        search.add(new JLabel("Student ID:"));
        search.add(mentorSearchId);
        JButton find = new JButton("Find top 5 mentors");
        find.addActionListener(e -> findMentors());
        search.add(find);
        panel.add(search, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        return panel;
    }

    private JPanel facultyPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Faculty information"));
        GridBagConstraints c = constraints();
        addField(form, c, 0, "Faculty ID", facultyId);
        addField(form, c, 1, "First name", facultyFirst);
        addField(form, c, 2, "Last name", facultyLast);
        addField(form, c, 3, "Department", facultyDepartment);
        addField(form, c, 4, "Primary research interest", facultyInterest);
        addField(form, c, 5, "Keywords (comma separated)", facultyKeywords);
        addField(form, c, 6, "Availability start", facultyStart);
        addField(form, c, 7, "Availability end", facultyEnd);
        JButton add = new JButton("Add faculty");
        add.addActionListener(e -> addFaculty());
        JButton load = new JButton("Load faculty by ID");
        load.addActionListener(e -> loadFacultyForEdit());
        JButton update = new JButton("Save faculty changes");
        update.addActionListener(e -> updateFaculty());
        JPanel facultyActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        facultyActions.add(add);
        facultyActions.add(load);
        facultyActions.add(update);
        c.gridx = 1; c.gridy = 8; c.gridwidth = 2; form.add(facultyActions, c);

        JPanel search = new JPanel(new FlowLayout(FlowLayout.LEFT));
        search.setBorder(BorderFactory.createTitledBorder("Faculty tools"));
        search.add(new JLabel("Faculty ID:"));
        search.add(collaboratorId);
        JButton studentsButton = new JButton("Find matching students");
        studentsButton.addActionListener(e -> findStudents());
        JButton collaborators = new JButton("Find collaborators");
        collaborators.addActionListener(e -> findCollaborators());
        search.add(studentsButton);
        search.add(collaborators);
        panel.add(search, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        return panel;
    }

    private JPanel adminPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        JPanel actions = new JPanel(new GridLayout(0, 2, 12, 12));
        actions.setBorder(BorderFactory.createTitledBorder("Administration and simulation"));
        JButton listStudents = new JButton("Display all students");
        listStudents.addActionListener(e -> showPeople(true));
        JButton listFaculty = new JButton("Display all faculty");
        listFaculty.addActionListener(e -> showPeople(false));
        JButton search = new JButton("Search record by ID");
        search.addActionListener(e -> searchRecord());
        JButton simulation = new JButton("Run Simulation");
        simulation.addActionListener(e -> runSimulation());
        JButton stats = new JButton("Display dataset statistics");
        stats.addActionListener(e -> showStats());
        JButton clear = new JButton("Clear results");
        clear.addActionListener(e -> resultsModel.setRowCount(0));
        actions.add(listStudents); actions.add(listFaculty); actions.add(search);
        actions.add(simulation); actions.add(stats); actions.add(clear);
        panel.add(actions, BorderLayout.CENTER);
        return panel;
    }

    private GridBagConstraints constraints() {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 7, 5, 7);
        c.anchor = GridBagConstraints.WEST;
        return c;
    }

    private void addField(JPanel panel, GridBagConstraints c, int row, String label, JTextField field) {
        c.gridy = row; c.gridx = 0; c.gridwidth = 1;
        panel.add(new JLabel(label), c);
        c.gridx = 1; panel.add(field, c);
    }

    private ArrayList<String> keywords(String text) {
        ArrayList<String> list = new ArrayList<String>();
        for (String s : text.split(",")) if (!s.trim().isEmpty()) list.add(s.trim());
        return list;
    }

    private int parseId(JTextField field) {
        int id = Integer.parseInt(field.getText().trim());
        if (id <= 0) throw new IllegalArgumentException("ID must be a positive number.");
        return id;
    }

    private boolean duplicateId(int id) {
        for (Student s : students) if (s.getId() == id) return true;
        for (Faculty f : faculty) if (f.getId() == id) return true;
        return false;
    }

    private void addStudent() {
        try {
            int id = parseId(studentId);
            if (duplicateId(id)) throw new IllegalArgumentException("That ID is already in use.");
            Student s = new Student(id, studentFirst.getText().trim(), studentLast.getText().trim(),
                    studentMajor.getText().trim(), studentInterest.getText().trim(), keywords(studentKeywords.getText()),
                    studentStart.getText().trim(), studentEnd.getText().trim());
            requireFields(s.getFirst(), s.getLast(), s.getMajor(), s.getInterest(), s.getStartTime(), s.getEndTime());
            students.add(s);
            status.setText(" Student added: " + s.getName());
            mentorSearchId.setText(String.valueOf(id));
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void addFaculty() {
        try {
            int id = parseId(facultyId);
            if (duplicateId(id)) throw new IllegalArgumentException("That ID is already in use.");
            Faculty f = new Faculty(id, facultyFirst.getText().trim(), facultyLast.getText().trim(),
                    facultyDepartment.getText().trim(), facultyInterest.getText().trim(), keywords(facultyKeywords.getText()),
                    facultyStart.getText().trim(), facultyEnd.getText().trim());
            requireFields(f.getFirst(), f.getLast(), f.getDepartment(), f.getInterest(), f.getStartTime(), f.getEndTime());
            faculty.add(f);
            status.setText(" Faculty member added: " + f.getName());
            collaboratorId.setText(String.valueOf(id));
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void loadStudentForEdit() {
        try {
            Student student = studentById(parseId(studentId));
            if (student == null) throw new IllegalArgumentException("Student ID was not found.");
            studentFirst.setText(student.getFirst());
            studentLast.setText(student.getLast());
            studentMajor.setText(student.getMajor());
            studentInterest.setText(student.getInterest());
            studentKeywords.setText(String.join(", ", student.getKeywords()));
            studentStart.setText(student.getStartTime());
            studentEnd.setText(student.getEndTime());
            status.setText(" Loaded student for editing: " + student.getName());
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void loadFacultyForEdit() {
        try {
            Faculty member = facultyById(parseId(facultyId));
            if (member == null) throw new IllegalArgumentException("Faculty ID was not found.");
            facultyFirst.setText(member.getFirst());
            facultyLast.setText(member.getLast());
            facultyDepartment.setText(member.getDepartment());
            facultyInterest.setText(member.getInterest());
            facultyKeywords.setText(String.join(", ", member.getKeywords()));
            facultyStart.setText(member.getStartTime());
            facultyEnd.setText(member.getEndTime());
            status.setText(" Loaded faculty member for editing: " + member.getName());
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void updateStudent() {
        try {
            int id = parseId(studentId);
            Student student = studentById(id);
            if (student == null) throw new IllegalArgumentException("Student ID was not found.");
            requireFields(studentFirst.getText(), studentLast.getText(), studentMajor.getText(),
                    studentInterest.getText(), studentStart.getText(), studentEnd.getText());
            student.setFirstName(studentFirst.getText().trim());
            student.setLastName(studentLast.getText().trim());
            student.setMajor(studentMajor.getText().trim());
            student.setInterest(studentInterest.getText().trim());
            student.setKeywords(keywords(studentKeywords.getText()));
            student.setStartTime(studentStart.getText().trim());
            student.setEndTime(studentEnd.getText().trim());
            status.setText(" Student updated: " + student.getName());
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void updateFaculty() {
        try {
            int id = parseId(facultyId);
            Faculty member = facultyById(id);
            if (member == null) throw new IllegalArgumentException("Faculty ID was not found.");
            requireFields(facultyFirst.getText(), facultyLast.getText(), facultyDepartment.getText(),
                    facultyInterest.getText(), facultyStart.getText(), facultyEnd.getText());
            member.setFirstName(facultyFirst.getText().trim());
            member.setLastName(facultyLast.getText().trim());
            member.setDepartment(facultyDepartment.getText().trim());
            member.setInterest(facultyInterest.getText().trim());
            member.setKeywords(keywords(facultyKeywords.getText()));
            member.setStartTime(facultyStart.getText().trim());
            member.setEndTime(facultyEnd.getText().trim());
            status.setText(" Faculty member updated: " + member.getName());
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void requireFields(String... values) {
        for (String v : values) if (v == null || v.trim().isEmpty())
            throw new IllegalArgumentException("Please complete all required fields, including valid availability times.");
    }

    private Student studentById(int id) {
        for (Student s : students) if (s.getId() == id) return s;
        return null;
    }
    private Faculty facultyById(int id) {
        for (Faculty f : faculty) if (f.getId() == id) return f;
        return null;
    }

    private void findMentors() {
        try {
            Student s = studentById(parseId(mentorSearchId));
            if (s == null) throw new IllegalArgumentException("Student ID was not found.");
            clearResults();
            List<StudentMatching.MatchResult> matches = StudentMatching.findMatches(s, faculty);
            // A max-priority queue keeps the highest-scoring mentor at its head.
            PriorityQueue<StudentMatching.MatchResult> ranking =
                    new PriorityQueue<StudentMatching.MatchResult>(
                            (a, b) -> Integer.compare(b.getScore(), a.getScore()));
            ranking.addAll(matches);
            int count = Math.min(5, ranking.size());
            for (int i = 0; i < count; i++) {
                StudentMatching.MatchResult m = ranking.poll();
                addResult("Mentor", m.getFaculty().getId(), m.getFaculty().getName(),
                        m.getFaculty().getDepartment(), m.getFaculty().getInterest(),
                        formatStudentPercentage(s, m.getFaculty(), m.getScore()), explain(m.getSharedInterests()));
            }
            status.setText(" Found " + matches.size() + " eligible mentors; displaying top " + count + ".");
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void findStudents() {
        try {
            Faculty f = facultyById(parseId(collaboratorId));
            if (f == null) throw new IllegalArgumentException("Faculty ID was not found.");
            clearResults();
            for (Student s : students) {
                StudentMatching.MatchResult match = StudentMatching.scoreMatch(s, f);
                if (match != null)
                    addResult("Student", s.getId(), s.getName(), s.getMajor(), s.getInterest(),
                            formatStudentPercentage(s, f, match.getScore()), explain(match.getSharedInterests()));
            }
            status.setText(" Displayed eligible students for " + f.getName() + ".");
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void findCollaborators() {
        try {
            Faculty selected = facultyById(parseId(collaboratorId));
            if (selected == null) throw new IllegalArgumentException("Faculty ID was not found.");
            clearResults();
            List<FacultyMatching.CollaborationResult> matches = FacultyMatching.findCollaborations(faculty);
            int shown = 0;
            for (FacultyMatching.CollaborationResult m : matches) {
                Faculty other = null;
                if (m.getFirstFaculty().getId() == selected.getId()) other = m.getSecondFaculty();
                if (m.getSecondFaculty().getId() == selected.getId()) other = m.getFirstFaculty();
                if (other != null) {
                    addResult("Collaborator", other.getId(), other.getName(), other.getDepartment(),
                            other.getInterest(), formatFacultyPercentage(m.getFirstFaculty(), m.getSecondFaculty(), m.getScore()), explain(m.getSharedInterests()));
                    shown++;
                }
            }
            status.setText(" Found " + shown + " potential collaborators for " + selected.getName() + ".");
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void showPeople(boolean showStudents) {
        clearResults();
        if (showStudents) for (Student s : students)
            addResult("Student", s.getId(), s.getName(), s.getMajor(), s.getInterest(), "-", s.getAvailability());
        else for (Faculty f : faculty)
            addResult("Faculty", f.getId(), f.getName(), f.getDepartment(), f.getInterest(), "-", f.getAvailability());
        status.setText(" Displaying " + (showStudents ? students.size() : faculty.size()) + " records.");
    }

    private void searchRecord() {
        String input = JOptionPane.showInputDialog(this, "Enter a student or faculty ID:");
        if (input == null) return;
        try {
            int id = Integer.parseInt(input.trim());
            clearResults();
            Student s = studentById(id);
            Faculty f = facultyById(id);
            if (s != null) addResult("Student", id, s.getName(), s.getMajor(), s.getInterest(), "-", s.getAvailability());
            else if (f != null) addResult("Faculty", id, f.getName(), f.getDepartment(), f.getInterest(), "-", f.getAvailability());
            else throw new IllegalArgumentException("No record found for ID " + id + ".");
        } catch (Exception ex) { error(ex.getMessage()); }
    }

    private void showStats() {
        JOptionPane.showMessageDialog(this,
                "Students: " + students.size() + "\nFaculty: " + faculty.size()
                + "\nPotential unique faculty pairs: " + ((long)faculty.size() * (faculty.size()-1) / 2),
                "ResearchConnect statistics", JOptionPane.INFORMATION_MESSAGE);
    }

    private void runSimulation() {
        if (students.isEmpty() || faculty.isEmpty()) {
            error("Both student and faculty datasets must have records before running a simulation.");
            return;
        }

        long eligible = 0;
        for (Student s : students) {
            eligible += StudentMatching.findMatches(s, faculty).size();
        }

        List<FacultyMatching.CollaborationResult> collaborations =
                new ArrayList<FacultyMatching.CollaborationResult>(FacultyMatching.findCollaborations(faculty));
        collaborations.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));

        clearResults();
        int shown = Math.min(5, collaborations.size());
        for (int i = 0; i < shown; i++) {
            FacultyMatching.CollaborationResult m = collaborations.get(i);
            addResult("Simulation",
                    m.getSecondFaculty().getId(),
                    m.getFirstFaculty().getName() + " + " + m.getSecondFaculty().getName(),
                    m.getFirstFaculty().getDepartment() + " / " + m.getSecondFaculty().getDepartment(),
                    "Faculty collaboration",
                    formatFacultyPercentage(m.getFirstFaculty(), m.getSecondFaculty(), m.getScore()),
                    explain(m.getSharedInterests()));
        }

        long uniquePairs = (long) faculty.size() * (faculty.size() - 1) / 2;
        String report = "Simulation complete (using loaded dataset)\n\n"
                + "Mentorship: " + students.size() + " students compared with " + faculty.size() + " faculty\n"
                + "Eligible student-faculty matches found: " + eligible + "\n\n"
                + "Collaboration: " + faculty.size() + " faculty, " + uniquePairs + " unique pairs possible\n"
                + "Eligible collaboration pairs: " + collaborations.size() + "\n\n"
                + "Top " + shown + " faculty collaborations by score are shown in the results table.";

        JOptionPane.showMessageDialog(this, report, "Simulation results", JOptionPane.INFORMATION_MESSAGE);
        status.setText(" Simulation finished using loaded data. Showing top " + shown + " faculty collaborations.");
    }

    private String formatStudentPercentage(Student student, Faculty member, int score) {
        return Math.max(0, Math.min(100, score)) + "%";
    }

    private String formatFacultyPercentage(Faculty first, Faculty second, int score) {
        int possibleKeywordMatches = Math.min(keywordSet(first.getKeywords()).size(),
                keywordSet(second.getKeywords()).size());
        boolean differentDepartments = first.getDepartment() != null
                && second.getDepartment() != null
                && !first.getDepartment().trim().equalsIgnoreCase(second.getDepartment().trim());
        int maximum = possibleKeywordMatches + 2 + (differentDepartments ? 1 : 0);
        if (maximum <= 0) return "0%";
        int percentage = (int)Math.round(100.0 * score / maximum);
        return Math.max(0, Math.min(100, percentage)) + "%";
    }

    private Set<String> keywordSet(List<String> keywords) {
        Set<String> normalized = new HashSet<String>();
        if (keywords != null) for (String keyword : keywords)
            if (keyword != null && !keyword.trim().isEmpty())
                normalized.add(keyword.trim().toLowerCase(Locale.ROOT));
        return normalized;
    }

    private String explain(List<String> shared) {
        return shared == null || shared.isEmpty() ? "Research relevance is low; availability overlaps."
                : String.join(", ", shared);
    }

    private void clearResults() { resultsModel.setRowCount(0); }
    private void addResult(String type, int id, String name, String department, String interest, String score, String explanation) {
        resultsModel.addRow(new Object[]{type, id, name, department, interest, score, explanation});
    }
    private void error(String message) {
        JOptionPane.showMessageDialog(this, message == null ? "Please check the entered information." : message,
                "ResearchConnect", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new ResearchConnectGUI().setVisible(true));
    }
}