        /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mymavenproject.gui;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import mymavenproject.domain.Subject;
import mymavenproject.dao.SubjectDAO;

/**
 *
 * @author manga
 */
public class SubjectGUI extends JFrame {

    private JLabel lblSubCode;
    private JTextField txtSubCode;
    private JLabel lblDescription;
    private JTextField txtDescription;
    private JTable tabModel;
    private JScrollPane scrl;
    private JButton btnSave;
    private JButton btnCancel;
    private JButton btnRead;
    private JButton btnDelete;
    private JPanel pnlButtons;
    private JPanel pnlSubjects;
    private JPanel pnlTable;
    private SubjectDAO dao = new SubjectDAO();
//    private JPanel pnl

    public SubjectGUI() {

        super("Add a Subject");
        setLayout(new GridLayout(2, 1));

        lblSubCode = new JLabel("Subject Code");
        txtSubCode = new JTextField(10);
        lblDescription = new JLabel("Description");
        txtDescription = new JTextField(30);

        DefaultTableModel tableModel = new DefaultTableModel();
        tabModel = new JTable(tableModel);
        String[] subject = {
            "Subject Code", "Description"
        };
        tableModel.setColumnIdentifiers(subject);
        scrl = new JScrollPane(tabModel);
        
        String []com = { "Subject Code to delete :",
            "-Select code to delete-"
            
        };
        JComboBox<String> comCode = new JComboBox<>(com);

        btnSave = new JButton("Save");
        btnCancel = new JButton("Cancel");
        btnRead = new JButton("Read");
        btnDelete = new JButton("Delete");

        pnlSubjects = new JPanel();
        pnlSubjects.setLayout(new GridLayout(2, 1));
        pnlSubjects.add(lblSubCode);
        pnlSubjects.add(txtSubCode);
        pnlSubjects.add(lblDescription);
        pnlSubjects.add(txtDescription);
      
        JPanel pnlBox = new JPanel();
        pnlBox.add(comCode);
        pnlTable = new JPanel();
        pnlTable.setLayout(new GridLayout(1, 2));
        pnlTable.add(scrl);
//        pnlTable.add(comCode);

        pnlButtons = new JPanel();
        pnlButtons.setLayout(new FlowLayout());
        pnlButtons.setSize(10, 200);
        pnlButtons.add(btnSave);
        pnlButtons.add(btnCancel);
        pnlButtons.add(btnRead);
        pnlButtons.add(btnDelete);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.setSize(700, 600);

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String subjectCode = (String) txtSubCode.getText();
                String description = (String) txtDescription.getText();

                if (!subjectCode.isEmpty() && !description.isEmpty()) {
//                    tableModel.addRow(new String[]{subjectCode, description});
                    txtSubCode.setText("");
                    txtDescription.setText("");
                    Subject s = new Subject(subjectCode, description);
                    SubjectDAO dao = new SubjectDAO();
                    dao.save(s);

                } else {
                    JOptionPane.showMessageDialog(null, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

        });
        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               SubjectDAO dao = new SubjectDAO();
               dao.getAll();
               System.exit(0);
            }

        });
        btnRead.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {      
                 tableModel.setRowCount(0);
                  ArrayList<Subject> subjects = new SubjectDAO().getAll();
                for (Subject s : subjects) {
                tableModel.addRow(new Object[]{s.getSubCode(), s.getSubjectDescription()});
                
                comCode.addItem(s.getSubCode());
            
                }
            }

        });
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            String code= "";
               boolean selectedItem = dao.delete(code);
 
                     if(selectedItem){
//                         boolean deleted = SubjectDAO.delete(selectedItem,);
                        JOptionPane.showMessageDialog(null, "SubjectCode deleted successfully.");
                          
//                         
                     }else{
                         JOptionPane.showMessageDialog(null, "Please select SubjectCode to delete.");  
                        }
                    }       
            
        });

        add(pnlSubjects);
        add(pnlTable);
        add(pnlBox);
        add(pnlButtons);

    }
} 
