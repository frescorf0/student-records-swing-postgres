package ui;

import dao.StudentDao;
import db.DatabaseConnection;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import java.util.Optional;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import model.Student;
import service.StudentService;

public class StudentAppFrame extends JFrame {
	private final StudentService studentService;
	private final JTextField codeField = new JTextField();
	private final JTextField nameField = new JTextField();
	private final JTextField emailField = new JTextField();
	private final JTextField gpaField = new JTextField();
	private final DefaultTableModel tableModel = new DefaultTableModel(
		new Object[]{"ID", "Code", "Full Name", "Email", "GPA"}, 0
	);
	private final JTable table = new JTable(tableModel);

	public StudentAppFrame(StudentService studentService) {
		this.studentService = studentService;
		setTitle("Student Records");
		setSize(780, 460);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		initLayout();
		initEvents();
		loadStudents();
	}

	private void initLayout() {
		JPanel formPanel = new JPanel(new GridLayout(2, 4, 8, 8));
		formPanel.add(new JLabel("Student Code"));
		formPanel.add(new JLabel("Full Name"));
		formPanel.add(new JLabel("Email"));
		formPanel.add(new JLabel("GPA (0-4)"));
		formPanel.add(codeField);
		formPanel.add(nameField);
		formPanel.add(emailField);
		formPanel.add(gpaField);

		JButton addBtn = new JButton("Add");
		JButton updateBtn = new JButton("Update");
		JButton deleteBtn = new JButton("Delete");
		JButton searchBtn = new JButton("Search");
		JButton refreshBtn = new JButton("Refresh");
		JButton clearBtn = new JButton("Clear");

		JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		actionsPanel.add(addBtn);
		actionsPanel.add(updateBtn);
		actionsPanel.add(deleteBtn);
		actionsPanel.add(searchBtn);
		actionsPanel.add(refreshBtn);
		actionsPanel.add(clearBtn);

		JPanel topPanel = new JPanel(new BorderLayout(6, 6));
		topPanel.add(formPanel, BorderLayout.CENTER);
		topPanel.add(actionsPanel, BorderLayout.SOUTH);

		add(topPanel, BorderLayout.NORTH);
		add(new JScrollPane(table), BorderLayout.CENTER);

		addBtn.addActionListener(e -> handleAdd());
		updateBtn.addActionListener(e -> handleUpdate());
		deleteBtn.addActionListener(e -> handleDelete());
		searchBtn.addActionListener(e -> handleSearch());
		refreshBtn.addActionListener(e -> loadStudents());
		clearBtn.addActionListener(e -> clearForm());
	}

	private void initEvents() {
		table.getSelectionModel().addListSelectionListener(e -> {
			int row = table.getSelectedRow();
			if (row >= 0) {
				codeField.setText(String.valueOf(tableModel.getValueAt(row, 1)));
				nameField.setText(String.valueOf(tableModel.getValueAt(row, 2)));
				emailField.setText(String.valueOf(tableModel.getValueAt(row, 3)));
				gpaField.setText(String.valueOf(tableModel.getValueAt(row, 4)));
			}
		});
	}

	private Student readForm() {
		double gpa = Double.parseDouble(gpaField.getText().trim());
		Student s = new Student();
		s.setStudent_code(codeField.getText().trim());
		s.setFull_name(nameField.getText().trim());
		s.setEmail(emailField.getText().trim());
		s.setGpa(gpa);
		return s;
	}

	private void handleAdd() {
		try {
			studentService.addStudent(readForm());
			loadStudents();
			clearForm();
		} catch (Exception ex) {
			showError(ex.getMessage());
		}
	}

	private void handleUpdate() {
		try {
			studentService.updateStudent(readForm());
			loadStudents();
		} catch (Exception ex) {
			showError(ex.getMessage());
		}
	}

	private void handleDelete() {
		try {
			studentService.deleteByCode(codeField.getText().trim());
			loadStudents();
			clearForm();
		} catch (Exception ex) {
			showError(ex.getMessage());
		}
	}

	private void handleSearch() {
		try {
			Optional<Student> found = studentService.findByCode(codeField.getText().trim());
			tableModel.setRowCount(0);
			if (found.isPresent()) {
				Student s = found.get();
				tableModel.addRow(new Object[]{s.getId(), s.getStudent_code(), s.getFull_name(), s.getEmail(), s.getGpa()});
			} else {
				JOptionPane.showMessageDialog(this, "Student not found.");
			}
		} catch (Exception ex) {
			showError(ex.getMessage());
		}
	}

	private void loadStudents() {
		try {
			List<Student> students = studentService.getAllStudents();
			tableModel.setRowCount(0);
			for (Student s : students) {
				tableModel.addRow(new Object[]{s.getId(), s.getStudent_code(), s.getFull_name(), s.getEmail(), s.getGpa()});
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			showError(ex.getMessage());
		}
	}

	private void clearForm() {
		codeField.setText("");
		nameField.setText("");
		emailField.setText("");
		gpaField.setText("");
	}

	private void showError(String message) {
		JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			DatabaseConnection dbConnection = new DatabaseConnection();
			StudentDao studentDao = new StudentDao(dbConnection);
			StudentService studentService = new StudentService(studentDao);
			new StudentAppFrame(studentService).setVisible(true);
		});
	}
	private void clearFields() {
	    codeField.setText("");
	    nameField.setText("");
	    emailField.setText("");
	    gpaField.setText("");
	    table.clearSelection();
	    codeField.requestFocusInWindow();
	}
}