package project1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;

public class SmartWasteApp {

    public static void main(String[] args) {
        new LoginFrame();
    }

    static void setTheme(JFrame f) {
        f.getContentPane().setBackground(new Color(245, 248, 250));
    }

    // ================= LOGIN =================
    static class LoginFrame extends JFrame {

        JTextField user;
        JPasswordField pass;
        JComboBox<String> role;

        LoginFrame() {
            setTitle("Login");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setDefaultCloseOperation(EXIT_ON_CLOSE);

            JPanel panel = new JPanel(new GridLayout(4,2,10,10));
            panel.setPreferredSize(new Dimension(300,200));

            user = new JTextField();
            pass = new JPasswordField();
            role = new JComboBox<>(new String[]{"User","Admin"});

            panel.add(new JLabel("Username"));
            panel.add(user);
            panel.add(new JLabel("Password"));
            panel.add(pass);
            panel.add(new JLabel("Role"));
            panel.add(role);

            JButton login = new JButton("Login");
            JButton reg = new JButton("Register");

            panel.add(login);
            panel.add(reg);

            JPanel main = new JPanel(new GridBagLayout());
            main.add(panel);
            add(main);
            login.addActionListener(e -> login());
            reg.addActionListener(e -> {
                DB.addUser(user.getText(), new String(pass.getPassword()));
                JOptionPane.showMessageDialog(this,"Registered");
            });

            setVisible(true);
        }

        void login() {
            if(role.getSelectedItem().equals("Admin") &&
               user.getText().equals("admin") &&
               new String(pass.getPassword()).equals("admin")) {
                new AdminDashboard();
                dispose();
            }
            else if(DB.checkUser(user.getText(), new String(pass.getPassword()))) {
                new UserDashboard(user.getText());
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Login");
            }
        }
    }

    // ================= USER =================
    static class UserDashboard extends JFrame {

        JTextField loc;
        JTextArea desc;
        JComboBox<String> waste;
        String username;

        UserDashboard(String user) {
            this.username = user;

            setTitle("User Dashboard");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLayout(null);
            setTheme(this);

            JLabel title = new JLabel("Submit Waste Report");
            title.setFont(new Font("Arial",Font.BOLD,18));
            title.setBounds(50,30,300,30);
            add(title);

            add(new JLabel("Location")).setBounds(50,100,100,25);
            loc = new JTextField();
            loc.setBounds(150,100,250,30);
            add(loc);

            add(new JLabel("Waste")).setBounds(50,150,100,25);
            waste = new JComboBox<>(new String[]{"Plastic","Organic","Electronic","Medical"});
            waste.setBounds(150,150,250,30);
            add(waste);

            add(new JLabel("Description")).setBounds(50,200,100,25);
            desc = new JTextArea();
            JScrollPane sp = new JScrollPane(desc);
            sp.setBounds(150,200,250,80);
            add(sp);

            JButton submit = new JButton("Submit");
            submit.setBounds(150,300,120,35);
            submit.setBackground(new Color(0,123,255));
            submit.setForeground(Color.WHITE);
            add(submit);

            JButton logout = new JButton("Logout");
            logout.setBounds(280,300,120,35);
            logout.setBackground(new Color(220,53,69));
            logout.setForeground(Color.WHITE);
            add(logout);

            submit.addActionListener(e -> {
                DB.addReport(username, loc.getText(),
                        waste.getSelectedItem().toString(),
                        "Medium", desc.getText());
                JOptionPane.showMessageDialog(this,"Submitted");
            });

            logout.addActionListener(e -> {
                new LoginFrame();
                dispose();
            });

            setVisible(true);
        }
    }

    // ================= ADMIN =================
    static class AdminDashboard extends JFrame {

        JTextArea area;
        JTextField searchField, idField;
        JComboBox<String> status;

        AdminDashboard() {

            setTitle("Admin Dashboard");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLayout(null);
            setTheme(this);

            // ===== LEFT (REPORTS) =====
            area = new JTextArea();
            area.setFont(new Font("Consolas",0,13));
            area.setEditable(false);

            JScrollPane sp = new JScrollPane(area);
            sp.setBounds(20,20,700,650);
            add(sp);

            // CLICK → AUTO ID SELECT
            area.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    try {
                        int pos = area.getCaretPosition();
                        int line = area.getLineOfOffset(pos);
                        int start = area.getLineStartOffset(line);

                        String text = area.getText(start,
                                area.getLineEndOffset(line)-start);

                        if(text.startsWith("ID:")) {
                            idField.setText(text.replace("ID:","").trim());
                        }
                    } catch(Exception ex){}
                }
            });

            // ===== RIGHT PANEL =====
            JPanel right = new JPanel();
            right.setLayout(null);
            right.setBackground(new Color(220,230,245));
            right.setBounds(750,20,350,650);
            add(right);

            searchField = new JTextField();
            searchField.setBounds(30,40,180,30);
            right.add(searchField);

            JButton search = new JButton("Search");
            search.setBounds(220,40,90,30);
            right.add(search);

            right.add(new JLabel("Selected ID")).setBounds(30,100,100,25);

            idField = new JTextField();
            idField.setBounds(150,100,100,30);
            right.add(idField);

            status = new JComboBox<>(new String[]{"Pending","In Progress","Resolved"});
            status.setBounds(30,160,200,30);
            right.add(status);

            JButton update = new JButton("Update Status");
            update.setBounds(30,210,200,35);
            update.setBackground(new Color(40,167,69));
            update.setForeground(Color.WHITE);
            right.add(update);

            JButton load = new JButton("Load All Reports");
            load.setBounds(30,270,200,35);
            right.add(load);

            JButton logout = new JButton("Logout");
            logout.setBounds(30,330,200,35);
            logout.setBackground(new Color(220,53,69));
            logout.setForeground(Color.WHITE);
            right.add(logout);

            // ===== ACTIONS =====
            load.addActionListener(e -> loadReports());
            search.addActionListener(e -> searchReports());
            update.addActionListener(e -> updateStatus());

            logout.addActionListener(e -> {
                new LoginFrame();
                dispose();
            });

            loadReports();
            setVisible(true);
        }

        void loadReports() {
            display(DB.getReports(""));
        }

        void searchReports() {
            display(DB.getReports(searchField.getText()));
        }

        void display(ArrayList<String> list) {
            area.setText("");
            for(String s : list) {
                area.append(s + "\n\n");
            }
        }

        void updateStatus() {
            try {
                int id = Integer.parseInt(idField.getText());
                DB.updateStatus(id, status.getSelectedItem().toString());
                loadReports();
                JOptionPane.showMessageDialog(this,"Updated");
            } catch(Exception e) {
                JOptionPane.showMessageDialog(this,"Invalid ID");
            }
        }
    }

    // ================= DATABASE =================
    static class DB {

        static final String URL = "jdbc:mysql://localhost:3306/waste_db";
        static final String USER = "root";
        static final String PASS = "root";

        static Connection getCon() throws Exception {
            return DriverManager.getConnection(URL, USER, PASS);
        }

        static void addUser(String u,String p) {
            try(Connection c=getCon()) {
                PreparedStatement ps=c.prepareStatement("INSERT INTO users VALUES(?,?)");
                ps.setString(1,u);
                ps.setString(2,p);
                ps.executeUpdate();
            } catch(Exception e){ e.printStackTrace(); }
        }

        static boolean checkUser(String u,String p) {
            try(Connection c=getCon()) {
                PreparedStatement ps=c.prepareStatement(
                        "SELECT * FROM users WHERE username=? AND password=?");
                ps.setString(1,u);
                ps.setString(2,p);
                return ps.executeQuery().next();
            } catch(Exception e){ return false; }
        }

        static void addReport(String user,String loc,String type,String danger,String desc) {
            try(Connection c=getCon()) {
                PreparedStatement ps=c.prepareStatement(
                        "INSERT INTO reports(user,location,waste_type,danger_level,description,status) VALUES(?,?,?,?,?,?)");
                ps.setString(1,user);
                ps.setString(2,loc);
                ps.setString(3,type);
                ps.setString(4,danger);
                ps.setString(5,desc);
                ps.setString(6,"Pending");
                ps.executeUpdate();
            } catch(Exception e){ e.printStackTrace(); }
        }

        static ArrayList<String> getReports(String loc) {
            ArrayList<String> list = new ArrayList<>();
            try(Connection c=getCon()) {
                String q = "SELECT * FROM reports WHERE location LIKE ?";
                PreparedStatement ps = c.prepareStatement(q);
                ps.setString(1,"%"+loc+"%");
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    list.add(
                        "ID: "+rs.getInt("id")+
                        "\nUser: "+rs.getString("user")+
                        "\nLocation: "+rs.getString("location")+
                        "\nWaste: "+rs.getString("waste_type")+
                        "\nDanger: "+rs.getString("danger_level")+
                        "\nDescription: "+rs.getString("description")+
                        "\nStatus: "+rs.getString("status")
                    );
                }
            } catch(Exception e){ e.printStackTrace(); }
            return list;
        }

        static void updateStatus(int id,String status) {
            try(Connection c=getCon()) {
                PreparedStatement ps=c.prepareStatement(
                        "UPDATE reports SET status=? WHERE id=?");
                ps.setString(1,status);
                ps.setInt(2,id);
                ps.executeUpdate();
            } catch(Exception e){ e.printStackTrace(); }
        }
    }
}