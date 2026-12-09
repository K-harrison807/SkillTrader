import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.*;
import javax.swing.*;
import javax.swing.border.*;

/*Campus SkillTrader desktop application. */
public class CampusSkillTrader extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel pages = new JPanel(cards);
    private final Color PURPLE = new Color(91, 49, 196), GREEN = new Color(35, 166, 98), BLUE = new Color(42, 105, 210);
    private String studentName = "John Doe";
    private String studentEmail = "voughan.buhr@campus.edu";
    private String studentNumber = "";
    private String studentBio = "";
    private final Map<String, String[]> demoUsers = new LinkedHashMap<String, String[]>();
    private final Map<String, java.util.List<String>> notifications = new HashMap<String, java.util.List<String>>();
    private Skill selectedSkill;
    /**skill traits thats has been given to different participants in the group */
    private final java.util.List<Skill> skills = Arrays.asList(
        new Skill("Java Programming", "Happyness Madlophe", "4.8 (15)", "I can help you with Java assignments, projects and exam preparation.", "Graphic Design", "</>"),
        new Skill("Graphic Design", "Malwandie Gule", "4.6 (8)", "I can teach Canva, posters, logos and presentation design.", "Java Programming", "✎"),
        new Skill("Maths Tutoring", "Voughan Buhr", "4.9 (20)", "I can help with algebra, calculus and test revision.", "PC Repairs", "∑"),
        new Skill("PC Repairs", "Keabetswe Harrison", "4.7 (12)", "I can troubleshoot laptops, software and basic hardware issues.", "Maths Tutoring", "⚒"),
        new Skill("Web Design", "Sibusiso Mhlongo", "4.7 (10)", "I can build simple responsive web pages with HTML and CSS.", "Database Basics", "W"),
        new Skill("Database Basics", "Oscar Sithole", "4.8 (11)", "I can help design MySQL tables, queries and reports.", "Web Design", "DB")
    );

    public CampusSkillTrader() {
        super("Campus SkillTrader");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setSize(900, 650); setMinimumSize(new Dimension(760, 560)); setLocationRelativeTo(null);
        pages.add(splash(), "splash"); pages.add(login(), "login"); pages.add(register(), "register"); pages.add(dashboard(), "dashboard");
        addDemoUsers();
        pages.add(browse(), "browse"); pages.add(details(), "details"); pages.add(trade(), "trade"); pages.add(messages(), "messages"); pages.add(profile(), "profile");
        add(pages); cards.show(pages, "splash");
        new javax.swing.Timer(1800, e -> cards.show(pages, "login")) {{ setRepeats(false); start(); }};
    }
/**the login section for all the participants  */
    private JPanel base() { JPanel p = new JPanel(new BorderLayout(0, 14)); p.setBackground(Color.WHITE); p.setBorder(new EmptyBorder(22, 34, 24, 34)); return p; }
    private void addDemoUsers() {
        demoUsers.put("happyness.madlophe@campus.edu", new String[]{"Happyness Tamia Madlophe", "happy123"});
        demoUsers.put("malwandie.gule@campus.edu", new String[]{"Malwandie Gule", "malwandie123"});
        demoUsers.put("voughan.buhr@campus.edu", new String[]{"Voughan Buhr", "voughan123"});
        demoUsers.put("keabetswe.harrison@campus.edu", new String[]{"Keabetswe Harrison", "keabetswe123"});
        demoUsers.put("sibusiso.mhlongo@campus.edu", new String[]{"Sibusiso Mhlongo", "sibusiso123"});
        demoUsers.put("oscar.sithole@campus.edu", new String[]{"Oscar Sithole", "oscar123"});
        for (String email : demoUsers.keySet()) notifications.put(email, new ArrayList<String>());
    }
    private JLabel label(String text, int size, boolean bold) { JLabel l = new JLabel(text); l.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size)); l.setForeground(new Color(30, 35, 55)); return l; }
    private JButton button(String text, Color color) { JButton b = new JButton(text); b.setForeground(Color.WHITE); b.setBackground(color); b.setFocusPainted(false); b.setBorder(new CompoundBorder(new LineBorder(color.darker(), 1, true), new EmptyBorder(10, 18, 10, 18))); return b; }
    private JButton secondaryButton(String text) { return button(text, new Color(75, 92, 140)); }
    private JPanel card() { JPanel p = new JPanel(); p.setBackground(Color.WHITE); p.setBorder(new CompoundBorder(new LineBorder(new Color(220,220,230)), new EmptyBorder(22, 26, 22, 26))); return p; }
    private void show(String page) { cards.show(pages, page); }
    private JPanel centered(JComponent content) { JPanel p = new JPanel(new GridBagLayout()); p.setBackground(Color.WHITE); p.add(content); return p; }
    private JTextField field(String hint) { JTextField f = new JTextField(22); f.setToolTipText(hint); f.setBorder(new CompoundBorder(new LineBorder(new Color(205,205,215)), new EmptyBorder(8,10,8,10))); return f; }
    private JPasswordField password() { JPasswordField f = new JPasswordField(22); f.setBorder(new CompoundBorder(new LineBorder(new Color(205,205,215)), new EmptyBorder(8,10,8,10))); return f; }
/**splash page description and designs */
    private JPanel splash() {
        JPanel p = new JPanel(); p.setBackground(new Color(247,245,255)); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.add(Box.createVerticalGlue()); JLabel icon = label("🎓  🤝", 64, false); icon.setAlignmentX(.5f); p.add(icon);
        JLabel title = label("CAMPUS\nSKILLTRADER", 31, true); title.setForeground(PURPLE); title.setAlignmentX(.5f); p.add(title);
        JLabel sub = label("Exchange Skills. Build Community.", 16, false); sub.setAlignmentX(.5f); p.add(Box.createVerticalStrut(12)); p.add(sub);
        JProgressBar progress = new JProgressBar(); progress.setIndeterminate(true); progress.setMaximumSize(new Dimension(230, 18)); progress.setAlignmentX(.5f); p.add(Box.createVerticalStrut(35)); p.add(progress); p.add(Box.createVerticalGlue()); return p;
    }

    private JPanel login() {
        JPanel c = card(); c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS)); c.setPreferredSize(new Dimension(390, 410));
        JLabel title = label("◉   Login", 22, true); title.setAlignmentX(.5f); c.add(title); c.add(Box.createVerticalStrut(28));
        JTextField email = field("Student Email"); email.setMaximumSize(new Dimension(330, 42)); JPasswordField pass = password(); pass.setMaximumSize(new Dimension(330,42));
        c.add(label("Student Email", 12, false)); c.add(email); c.add(Box.createVerticalStrut(10)); c.add(label("Password", 12, false)); c.add(pass); c.add(Box.createVerticalStrut(10)); c.add(new JCheckBox("Remember me"));
        JButton login = button("Login", PURPLE); login.setMaximumSize(new Dimension(330,42)); c.add(Box.createVerticalStrut(10)); c.add(login);
        JPanel bottom = new JPanel(); bottom.setBackground(Color.WHITE); bottom.add(label("Don't have an account?", 12, false)); JButton reg = new JButton("Register"); reg.setForeground(BLUE); reg.setBorderPainted(false); reg.setContentAreaFilled(false); bottom.add(reg); c.add(bottom);
        login.addActionListener(e -> { String name = tryLogin(email.getText().trim(), new String(pass.getPassword())); if (name != null) { studentName=name; studentEmail=email.getText().trim().toLowerCase(); loadProfile(); show("dashboard"); } }); reg.addActionListener(e -> show("register"));
        return centered(c);
    }

    private String tryLogin(String email, String pass) {
        if (email.isEmpty() || pass.isEmpty()) { JOptionPane.showMessageDialog(this,"Enter your email and password."); return null; }
        try { String name = Database.login(email,pass); if (name == null) JOptionPane.showMessageDialog(this,"Incorrect email or password."); return name; }
        catch (SQLException ex) { String[] demo = demoUsers.get(email.toLowerCase()); if (demo != null && demo[1].equals(pass)) return demo[0]; JOptionPane.showMessageDialog(this,"Incorrect demo details. See USERS_AND_LOGIN_DETAILS.md for the six accounts.\n\nTo use MySQL, run database/skilltrader.sql and add Connector/J.\n" + ex.getMessage()); return null; }
    }
    private void loadProfile() {
        try {
            Database.UserProfile profile = Database.getProfile(studentEmail);
            if (profile != null) { studentName = profile.fullName; studentNumber = profile.studentNumber; studentBio = profile.bio; }
        } catch (SQLException ignored) {
           /**code would not run without the database */
        }
    }

    private JPanel register() {
        JPanel c = card(); c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS)); c.setPreferredSize(new Dimension(390,540)); JLabel title=label("◉   Create Account",22,true); title.setAlignmentX(.5f); c.add(title); c.add(Box.createVerticalStrut(23));
        JTextField name=field("Full Name"), studentNumber=field("Student Number"), email=field("Student Email"); JPasswordField pass=password(), confirm=password();
        for (JComponent x : new JComponent[]{name,studentNumber,email,pass,confirm}) x.setMaximumSize(new Dimension(330,42));
        addLabeled(c,"Full Name",name); addLabeled(c,"Student Number",studentNumber); addLabeled(c,"Student Email",email); addLabeled(c,"Password",pass); addLabeled(c,"Confirm Password",confirm);
        JButton b=button("Register",GREEN); b.setMaximumSize(new Dimension(330,42)); c.add(b); JPanel bottom=new JPanel(); bottom.setBackground(Color.WHITE); bottom.add(label("Already have an account?",12,false)); JButton l=new JButton("Login"); l.setForeground(BLUE);l.setBorderPainted(false);l.setContentAreaFilled(false);bottom.add(l);c.add(bottom);
        l.addActionListener(e->show("login")); b.addActionListener(e->{ if(name.getText().trim().isEmpty()||studentNumber.getText().trim().isEmpty()||email.getText().trim().isEmpty()||pass.getPassword().length==0){JOptionPane.showMessageDialog(this,"Please complete every field.");return;} if(!email.getText().trim().toLowerCase().endsWith("@campus.edu")){JOptionPane.showMessageDialog(this,"Use a campus email address ending in @campus.edu.");return;} if(!Arrays.equals(pass.getPassword(),confirm.getPassword())){JOptionPane.showMessageDialog(this,"Passwords do not match.");return;} try {Database.register(studentNumber.getText().trim(),name.getText().trim(),email.getText().trim().toLowerCase(),new String(pass.getPassword())); JOptionPane.showMessageDialog(this,"Account created and saved to MySQL. Please log in.");show("login");} catch(SQLException ex){JOptionPane.showMessageDialog(this,"Registration could not be completed. Student number or email may already exist.\n\n"+ex.getMessage());} }); return centered(c);
    }
    private void addLabeled(JPanel p,String title,JComponent component){p.add(label(title,12,false));p.add(component);p.add(Box.createVerticalStrut(8));}

    private JPanel dashboard() { JPanel p=base(); p.add(header("☰", "Campus SkillTrader", "◉"),BorderLayout.NORTH); JPanel body=new JPanel();body.setBackground(Color.WHITE);body.setLayout(new BoxLayout(body,BoxLayout.Y_AXIS)); JLabel welcome=label("",24,true); welcome.setForeground(PURPLE); body.add(welcome);body.add(label("What would you like to do today?",14,false));body.add(Box.createVerticalStrut(18)); JPanel grid=new JPanel(new GridLayout(2,3,14,14));grid.setBackground(Color.WHITE); addMenu(grid,"⌕","Browse Skills","browse");addMenu(grid,"↔","My Trades","trade");addMenu(grid,"●","Messages","messages");addMenu(grid,"♟","My Profile","profile");addMenu(grid,"♟","Notifications","notifications");addMenu(grid,"⚙","Settings","settings");body.add(grid);body.add(Box.createVerticalStrut(16)); JButton logout=button("Log out / Switch account", new Color(232, 90, 75)); logout.addActionListener(e->show("login"));body.add(logout);p.add(body);p.addComponentListener(new ComponentAdapter(){public void componentShown(ComponentEvent e){welcome.setText("Welcome, "+studentName+"! 👋");}});return p; }
    private JPanel header(String left,String title,String right){JPanel h=new JPanel(new BorderLayout());h.setBackground(Color.WHITE);h.setBorder(new MatteBorder(0,0,1,0,new Color(220,220,220)));h.add(label(left,25,false),BorderLayout.WEST);JLabel t=label(title,18,true);t.setForeground(PURPLE);t.setHorizontalAlignment(SwingConstants.CENTER);h.add(t);h.add(label(right,23,false),BorderLayout.EAST);return h;}
    private void addMenu(JPanel g,String icon,String title,String page){JButton b=new JButton("<html><center><span style='font-size:28px;color:#5b31c4'>"+icon+"</span><br><b>"+title+"</b></center></html>");b.setForeground(new Color(30,35,55));b.setBackground(new Color(246,248,255));b.setFocusPainted(false);b.setBorder(new LineBorder(new Color(190,205,235)));b.addActionListener(e->{if(page.equals("notifications"))showNotifications();else if(page.equals("settings"))JOptionPane.showMessageDialog(this,"Settings\n• Theme: Campus Purple\n• Email notifications: On");else show(page);});g.add(b);}
    private void showNotifications() { java.util.List<String> notes=notifications.get(studentEmail); String message=(notes==null||notes.isEmpty())?"You are all caught up — no new notifications.":String.join("\n\n",notes); if(notes!=null) notes.clear(); JOptionPane.showMessageDialog(this,message,"Notifications",JOptionPane.INFORMATION_MESSAGE); }

    private JPanel browse(){JPanel p=base();p.add(titleBar("Browse Skills","dashboard"),BorderLayout.NORTH);JPanel body=new JPanel(new BorderLayout(8,10));body.setBackground(Color.WHITE);JPanel search=new JPanel(new FlowLayout(FlowLayout.LEFT));search.setBackground(Color.WHITE);JTextField q=field("Search skills...");JButton sb=button("Search",BLUE);search.add(q);search.add(sb);body.add(search,BorderLayout.NORTH);JPanel list=new JPanel();list.setBackground(Color.WHITE);list.setLayout(new BoxLayout(list,BoxLayout.Y_AXIS));for(Skill s:skills) list.add(skillRow(s));JScrollPane scroll=new JScrollPane(list);scroll.setBorder(null);body.add(scroll);sb.addActionListener(e->{String term=q.getText().toLowerCase();for(Component x:list.getComponents())x.setVisible(x.getName().toLowerCase().contains(term));list.revalidate();});p.add(body);return p;}
    private JPanel skillRow(Skill s){
        JPanel r=new JPanel(new BorderLayout(14,0)); r.setName(s.name.toLowerCase()); r.setMaximumSize(new Dimension(800,96));
        r.setBackground(new Color(248,250,255)); r.setBorder(new CompoundBorder(new LineBorder(new Color(190,205,235)),new EmptyBorder(10,12,10,12)));
        String category = s.name.startsWith("Java") ? "JAVA" : s.name.startsWith("Graphic") ? "DESIGN" : s.name.startsWith("Maths") ? "MATHS" : "REPAIRS";
        JLabel badge=label("<html><center>"+category+"<br><span style='font-size:10px'>SKILL</span></center></html>",12,true);
        badge.setForeground(Color.BLACK); badge.setOpaque(true); badge.setBackground(new Color(213,225,255)); badge.setHorizontalAlignment(SwingConstants.CENTER); badge.setPreferredSize(new Dimension(72,62)); r.add(badge,BorderLayout.WEST);
        JPanel info=new JPanel(); info.setBackground(new Color(248,250,255)); info.setLayout(new BoxLayout(info,BoxLayout.Y_AXIS));
        JLabel skillName=label("Skill: "+s.name,16,true); skillName.setForeground(Color.BLACK); info.add(skillName);
        JLabel owner=label("Offered by: "+s.owner+"   |   Rating: ★ "+s.rating,12,false); owner.setForeground(Color.BLACK); info.add(owner);
        String preview=s.description.length()>68?s.description.substring(0,68)+"...":s.description;
        JLabel summary=label("What you get: "+preview,11,false); summary.setForeground(new Color(45,45,45)); info.add(summary); r.add(info);
        JButton v=button("View Details",BLUE);v.addActionListener(e->{selectedSkill=s;show("details");});r.add(v,BorderLayout.EAST);return r;
    }
    private JPanel titleBar(String title,String back){JPanel p=new JPanel(new BorderLayout());p.setBackground(Color.WHITE);JButton b=new JButton("← Back");b.addActionListener(e->show(back));p.add(b,BorderLayout.WEST);JLabel l=label(title,21,true);l.setHorizontalAlignment(SwingConstants.CENTER);p.add(l);return p;}

    private JPanel details(){JPanel p=base();p.add(titleBar("Skill Details","browse"),BorderLayout.NORTH);JPanel b=new JPanel();b.setBackground(Color.WHITE);b.setLayout(new BoxLayout(b,BoxLayout.Y_AXIS));JLabel name=label("Java Programming",25,true), who=label("★ 4.8 (15)  •  Offered by Sarah K.",14,false),description=label("",14,false), need=label("",14,false);b.add(name);b.add(who);b.add(Box.createVerticalStrut(22));b.add(label("Description:",15,true));b.add(description);b.add(Box.createVerticalStrut(18));b.add(label("What I Need:",15,true));b.add(need);b.add(Box.createVerticalStrut(25));JButton req=button("Request Trade",GREEN);req.addActionListener(e->show("trade"));b.add(req);p.add(b);
        p.addComponentListener(new ComponentAdapter(){public void componentShown(ComponentEvent e){Skill s=selectedSkill==null?skills.get(0):selectedSkill;name.setText(s.name);who.setText("★ "+s.rating+"  •  Offered by "+s.owner);description.setText("<html><div style='width:500px'>"+s.description+"</div></html>");need.setText(s.need);}});return p;}
    private JPanel trade(){JPanel p=base();p.add(titleBar("↔   Request Trade","details"),BorderLayout.NORTH);JPanel b=new JPanel();b.setBackground(Color.WHITE);b.setLayout(new BoxLayout(b,BoxLayout.Y_AXIS));JLabel receive=label("",15,true);JLabel offer=label("",15,true);b.add(label("You will receive:",14,false));b.add(receive);b.add(Box.createVerticalStrut(20));b.add(label("You will offer:",14,false));b.add(offer);b.add(Box.createVerticalStrut(18));b.add(label("Message (Optional)",14,false));JTextArea msg=new JTextArea(4,30);msg.setBorder(new LineBorder(new Color(205,205,215)));b.add(new JScrollPane(msg));JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT));actions.setBackground(Color.WHITE);JButton send=button("Send Request",PURPLE);JButton cancel=secondaryButton("Cancel");actions.add(send);actions.add(cancel);b.add(actions);send.addActionListener(e->{Skill s=selectedSkill==null?skills.get(0):selectedSkill; addNotification(emailForPerson(s.owner),studentName+" sent you a trade request for "+s.name+".");JOptionPane.showMessageDialog(this,"Trade request sent to "+s.owner+"! They will see it in Notifications.");show("dashboard");});cancel.addActionListener(e->show("details"));p.add(b);p.addComponentListener(new ComponentAdapter(){public void componentShown(ComponentEvent e){Skill s=selectedSkill==null?skills.get(0):selectedSkill;receive.setText(s.name+" — offered by "+s.owner);offer.setText(s.need+" — your offered skill");}});return p;}
    private String emailForPerson(String person) { for (Map.Entry<String,String[]> entry:demoUsers.entrySet()) if(entry.getValue()[0].startsWith(person.split(" ")[0])) return entry.getKey(); return studentEmail; }
    private void addNotification(String email, String note) { java.util.List<String> list=notifications.get(email); if(list!=null) list.add(note); }
    private JPanel messages(){
        JPanel p=base(); p.setBackground(new Color(238,242,255)); p.add(titleBar("Messages","dashboard"),BorderLayout.NORTH);
        JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT); split.setBorder(new LineBorder(new Color(190,205,235))); split.setBackground(new Color(238,242,255));
        DefaultListModel<String> model=new DefaultListModel<>(); for(String name:new String[]{"Happyness Tamia Madlophe","Malwandie Gule","Voughan Buhr","Keabetswe Harrison","Sibusiso Mhlongo","Oscar Sithole"}) model.addElement(name);
        JList<String> list=new JList<>(model); list.setBackground(new Color(244,247,255));list.setSelectionBackground(PURPLE);list.setSelectionForeground(Color.WHITE);list.setBorder(new EmptyBorder(10,10,10,10));
        list.setCellRenderer(new DefaultListCellRenderer(){public Component getListCellRendererComponent(JList<?> l,Object value,int index,boolean selected,boolean focus){JLabel cell=(JLabel)super.getListCellRendererComponent(l,value,index,selected,focus);cell.setText("<html><b>"+value+"</b><br><span style='color:#149447'>● Online</span></html>");cell.setBorder(new EmptyBorder(9,8,9,8));return cell;}});
        split.setLeftComponent(new JScrollPane(list)); JPanel chat=new JPanel(new BorderLayout(10,10));chat.setBorder(new EmptyBorder(14,14,14,14));chat.setBackground(new Color(226,232,255));
        JLabel chatTitle=label("Select a conversation",18,true); chatTitle.setForeground(PURPLE); chat.add(chatTitle,BorderLayout.NORTH);
        JTextArea transcript=new JTextArea();transcript.setEditable(false);transcript.setForeground(new Color(28,35,55));transcript.setBackground(Color.WHITE);transcript.setBorder(new EmptyBorder(15,15,15,15));transcript.setFont(new Font("SansSerif",Font.PLAIN,14));chat.add(new JScrollPane(transcript));
        list.addListSelectionListener(e->{if(!e.getValueIsAdjusting()){String friend=list.getSelectedValue();if(friend!=null){chatTitle.setText(friend+"  •  Online");transcript.setText("Hi "+studentName+"! Let's trade skills and help each other.\n\n                                  Hello! I am ready to learn and share.");}}}); list.setSelectedIndex(0);
        JPanel input=new JPanel(new BorderLayout(8,0));input.setBackground(new Color(226,232,255));JTextField message=field("Type a message...");JButton send=button("Send Message",BLUE);input.add(message);input.add(send,BorderLayout.EAST);chat.add(input,BorderLayout.SOUTH);
        send.addActionListener(e->{if(!message.getText().trim().isEmpty()){String friend=list.getSelectedValue(); transcript.append("\n\n                                  "+studentName+": "+message.getText());if(friend!=null)addNotification(emailForPerson(friend),studentName+" sent you a new chat message.");message.setText("");}});split.setRightComponent(chat);split.setDividerLocation(285);p.add(split);return p;
    }
    private JPanel profile(){
        JPanel p=base(); p.add(titleBar("My Profile","dashboard"),BorderLayout.NORTH);
        JPanel b=new JPanel(); b.setBackground(Color.WHITE); b.setLayout(new BoxLayout(b,BoxLayout.Y_AXIS));
        JLabel avatar=label("●",55,false); avatar.setForeground(PURPLE); b.add(avatar);
        JLabel name=label("",21,true), email=label("",13,false), number=label("",13,false), bio=label("",13,false), offers=label("",13,false), needs=label("",13,false);
        b.add(name); b.add(label("Campus SkillTrader member",13,false)); b.add(email); b.add(number); b.add(Box.createVerticalStrut(8)); b.add(bio); b.add(Box.createVerticalStrut(18));
        b.add(label("Skills I Offer",15,true)); b.add(offers); b.add(Box.createVerticalStrut(14)); b.add(label("Skills I Need",15,true)); b.add(needs);
        JButton edit=button("Edit Profile",PURPLE); edit.addActionListener(e->editProfile(name,bio)); b.add(Box.createVerticalStrut(20)); b.add(edit); p.add(b);
        p.addComponentListener(new ComponentAdapter(){public void componentShown(ComponentEvent e){loadProfile();name.setText(studentName);email.setText("Email: "+studentEmail);number.setText(studentNumber.isEmpty()?"":"Student number: "+studentNumber);bio.setText(studentBio.isEmpty()?"Bio: No bio added yet.":"Bio: "+studentBio);String[] set=skillSet(studentEmail);offers.setText("• "+set[0]+"\n• "+set[1]);needs.setText("• "+set[2]+"\n• "+set[3]);}});return p;
    }
    private void editProfile(JLabel nameLabel, JLabel bioLabel) {
        JTextField nameField = new JTextField(studentName, 25);
        JTextArea bioArea = new JTextArea(studentBio, 4, 25); bioArea.setLineWrap(true); bioArea.setWrapStyleWord(true);
        JPanel form = new JPanel(); form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS)); form.add(label("Full name", 13, true)); form.add(nameField); form.add(Box.createVerticalStrut(10)); form.add(label("Bio", 13, true)); form.add(new JScrollPane(bioArea));
        int result = JOptionPane.showConfirmDialog(this, form, "Edit My Profile", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;
        String updatedName = nameField.getText().trim(), updatedBio = bioArea.getText().trim();
        if (updatedName.isEmpty()) { JOptionPane.showMessageDialog(this, "Your full name cannot be empty."); return; }
        try {
            if (Database.updateProfile(studentEmail, updatedName, updatedBio)) {
                studentName = updatedName; studentBio = updatedBio; nameLabel.setText(studentName); bioLabel.setText(studentBio.isEmpty()?"Bio: No bio added yet.":"Bio: "+studentBio);
                JOptionPane.showMessageDialog(this, "Profile saved to the skilltrader database.", "Saved", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Profile could not be saved to MySQL.\n" + ex.getMessage(), "Database error", JOptionPane.ERROR_MESSAGE); }
    }
    private String[] skillSet(String email){ if(email.startsWith("happyness"))return new String[]{"Java Programming","Study Notes","Graphic Design","Maths Tutoring"};if(email.startsWith("malwandie"))return new String[]{"Graphic Design","Presentation Design","Java Programming","Web Design"};if(email.startsWith("voughan"))return new String[]{"Maths Tutoring","Excel Spreadsheets","PC Repairs","Graphic Design"};if(email.startsWith("keabetswe"))return new String[]{"PC Repairs","Software Installation","Maths Tutoring","Database Basics"};if(email.startsWith("sibusiso"))return new String[]{"Web Design","HTML & CSS","Database Basics","Java Programming"};return new String[]{"Database Basics","MySQL Queries","Web Design","PC Repairs"}; }
    private static class Skill {String name,owner,rating,description,need,icon;Skill(String n,String o,String r,String d,String need,String i){name=n;owner=o;rating=r;description=d;this.need=need;icon=i;}}
}
