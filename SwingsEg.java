/*
1. username
2. passwd
3. email
4. gender
5. course
6. submit
*/

import javax.swing.*;

class SwingsEg {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Personal Info");

        // Disable layout manager
        frame.setLayout(null);

        // Username
        JLabel label1 = new JLabel("Username : ");
        label1.setBounds(50, 30, 100, 30);
        frame.add(label1);

        JTextField text1 = new JTextField();
        text1.setBounds(150, 30, 200, 30);
        frame.add(text1);


        // Password
        JLabel label2 = new JLabel("Password : ");
        label2.setBounds(50, 80, 100, 30);
        frame.add(label2);

        JTextField text2 = new JTextField();
        text2.setBounds(150, 80, 200, 30);
        frame.add(text2);


        // Gender
        JLabel label3 = new JLabel("Gender : ");
        label3.setBounds(50, 130, 100, 30);
        frame.add(label3);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150, 130, 70, 30);
        frame.add(male);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(230, 130, 80, 30);
        frame.add(female);

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);


        // Email
        JLabel label4 = new JLabel("Email ID : ");
        label4.setBounds(50, 180, 100, 30);
        frame.add(label4);

        JTextField text3 = new JTextField();
        text3.setBounds(150, 180, 200, 30);
        frame.add(text3);


        // Course
        JLabel label5 = new JLabel("Course : ");
        label5.setBounds(50, 230, 100, 30);
        frame.add(label5);

        String[] subjects = {"JAVA", "Python", "C++", "SQL"};

        JList<String> list = new JList<>(subjects);
        list.setBounds(150, 230, 200, 70);
        frame.add(list);


        // Submit
        JButton button = new JButton("Submit");
        button.setBounds(150, 320, 100, 35);
        frame.add(button);


        frame.setSize(420, 420);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}