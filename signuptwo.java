import javax.swing.*;
import java.awt.*;
//import java.util.*;
//import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
//import java.sql.*;




public class signuptwo extends JFrame implements ActionListener{
    long random;
    JTextField pan,adhar;
    JButton next;
    JRadioButton male,female,married,unmarried,other;
     JComboBox <String>relegion , category , occupation,education,income;
    JRadioButton  syes, sno,eyes,eno;
    ButtonGroup maritalgroup,marital1group;
String formno;

    signuptwo(String formno){
        this.formno=formno;
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM-PAGE 2");


        
        JLabel additionaldetails= new JLabel("page 2: Additional Details");
        additionaldetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionaldetails.setBounds(290,80,400,30);
        add(additionaldetails);

        JLabel name= new JLabel("Religion:");
        name.setFont(new Font("Raleway",Font.BOLD, 20));
        name.setBounds(100,140,100,30);
        add(name);

        String valRelegion[]={"Hindu","Muslim","Sikh","Christian","Other"};
        relegion= new JComboBox<>(valRelegion);
         relegion.setBounds(300,140,400,30);
         relegion.setBackground(Color.WHITE);
        add(relegion);

      



        JLabel fname= new JLabel("Category:");
        fname.setFont(new Font("Raleway", Font.BOLD,20));
        fname.setBounds(100,190,200,30);
        add(fname);

        String valCategory[]={"General","OBC","SC","ST","Other"};
         category = new JComboBox<>(valCategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
        add(category);

       

        JLabel dob= new JLabel("Income:");
        dob.setFont(new Font("Raleway", Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);

         String incomeCategory[]={"Null","<1,50,000","<2,50,000","<5,00,000","upto 10,00,000"};
        income = new JComboBox<>(incomeCategory);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.WHITE);
        add(income);
        
       


        /*JDateChooser dateChooser = new JDateChooser();
        dateChooser.setBounds(300,240,400,30);
        dateChooser.setForeground(new Color(105,105,105));
        add(dateChooser); */ 
        
        JLabel gender= new JLabel("Educational:");
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        gender.setBounds(100,290,200,30);
        add(gender);

      


        JLabel email=new JLabel("Qualification:");
        email.setFont(new Font("Raleway",Font.BOLD,20));
        email.setBounds(100,315,200,30);
        add(email);

         String educationalValues[]={"Non-Graduation","Graduate","Post Graduation","Doctrate","Others"};
        education= new JComboBox<>(educationalValues);
        education.setBounds(300,315,400,30);
        education.setBackground(Color.WHITE);
        add(education);

        

        JLabel marital=new JLabel("Occuption:");
        marital.setFont(new Font("Raleway",Font.BOLD,20));
        marital.setBounds(100,390,200,30);
        add(marital);

         String occupationValue[]={"Salaried","Self-Employed","Business-Man","Student","Retired","Others"};
        occupation = new JComboBox<>(occupationValue);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.WHITE);
        add(occupation);

    

        JLabel address=new JLabel("Pan Number:");
        address.setFont(new Font("Raleway",Font.BOLD,20));
        address.setBounds(100,440,200,30);
        add(address);

        pan = new JTextField();
       pan.setFont(new Font("Raleway", Font.BOLD,14));
       pan.setBounds(300,440,400,30);
        add(pan);

        JLabel city =new JLabel("Adhar Number:");
        city.setFont(new Font("Raleway",Font.BOLD,20));
        city.setBounds(100,490,200,30);
        add(city);

        adhar = new JTextField();
       adhar.setFont(new Font("Raleway",Font.BOLD,14));
      adhar.setBounds(300,490,400,30);
        add(adhar);


        JLabel state=new JLabel("Senior Citizen:");
        state.setFont(new Font("Raleway",Font.BOLD,20));
        state.setBounds(100,540,200,30);
        add(state);

         syes = new JRadioButton("Yes");
        syes.setFont(new Font("Raleway",Font.BOLD,20));
        syes.setBounds(350,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);

          sno= new JRadioButton("other");
        sno.setFont(new Font("Raleway",Font.BOLD,20));
        sno.setBounds(460,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);

        maritalgroup = new ButtonGroup();
        maritalgroup.add(syes);
        maritalgroup.add(sno);
       

        JLabel pincode=new JLabel("Existing account:");
        pincode.setFont(new Font("Raleway",Font.BOLD,20));
        pincode.setBounds(100,590,200,30);
        add(pincode);

        eyes =new JRadioButton("Yes");
        eyes.setFont(new Font("Raleway",Font.BOLD,20));
        eyes.setBounds(350,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

         eno =new JRadioButton("other");
        eno.setFont(new Font("Raleway",Font.BOLD,20));
        eno.setBounds(460,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);

        marital1group = new ButtonGroup();
        marital1group.add(eyes);
        marital1group.add(eno);
        //marital1group.add(other);


    

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);



        getContentPane().setBackground(Color.WHITE);

        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
       
        String srelegion= (String) relegion.getSelectedItem();
        String scategory=(String) category.getSelectedItem();
        String sincome=(String) income.getSelectedItem();
        String seducation =(String) education.getSelectedItem();
        String soccupation=(String) occupation.getSelectedItem();
        String seniorcitizen=null;
       //String existingaccount=null;
        if(syes.isSelected()){
            seniorcitizen="Yes";
        }else if(sno.isSelected()){
            seniorcitizen="No";
        }
        String existingaccount=null;
        if(eyes.isSelected()){
            existingaccount="Yes";
        }else if(eno.isSelected()){
            existingaccount="No";
        }
        
        String span=pan.getText();
        String sadhar=adhar.getText();
        try{
           
                Conn c = new Conn();
                String query=" insert into signuptwo  values('"+formno+"','"+srelegion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"', '"+span+"','"+sadhar+"','"+seniorcitizen+"','"+existingaccount+"')";  
                c.s.executeUpdate(query);

                setVisible(false);
                new signupthree(formno).setVisible(true);
                 
        }catch(Exception e){
            System.out.println(e);
        }

    }
    public static void main(String args[]){
        new signuptwo("").setVisible(true);
    }
    
}

