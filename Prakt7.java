import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

//1 klase
class Crectangle {
    private double a, b;

    // konstruktors
    public Crectangle(double a, double b){
        this.a = a;
        this.b = b;
    }

    // Aprekina taisnstura laukumu un atgriez rezultatu
    // Parametri nav nepieciesami, jo malas tiek !!!!glabatas klases!!!!! laukos a un b
    // Un malas tiek !!!inicializetas konstruktora!!! 
    public double area(){
        double area = this.a * this.b;
        return area;
    }

    // metode printArea, lai izvadit datus, void, jo metode neatgriez vertibu
    public void printArea(){
        double result = area();
        System.out.println("Area: " + result);
    }
}

//2 klase     
class Planet {
    protected double distance; //distacnija no planetas lidz saulei km
    protected double revolve; // planetas pilns apgriezienas diena

    //konstruktors
    public Planet(double distance, double revolve){
        this.distance = distance;
        this.revolve = revolve;
    }
}

class Earth extends Planet{
    private double circumreference;

    //konstruktors
    public Earth(double distance, double revolve){
        super(distance, revolve);
        this.circumreference = 2 * this.distance * Math.PI;
    }

    //metode 
    public String show (){
        String text = "Distance: " + distance + " km\nRevolve: " + revolve + " days\nCircumreference: " + circumreference + " km";
        return text;

    }
}


public class Prakt7{ 
    public static void main(String[] args) {


        //izveidot laukumu
        JFrame frame = new JFrame("Crectangle and Earth");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(0,1));

        //1 klase

        //ievad laukums taisnsturam --a
        JTextField inputField1 = new JTextField(15);

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row1.add(new JLabel("Rectangle side, a = "));
        row1.add(inputField1);
        frame.add(row1);

        //ievad laukums taisnsturam --b
        JTextField inputField2 = new JTextField(15);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row2.add(new JLabel("Rectangle side, b = "));
        row2.add(inputField2);
        frame.add(row2);

        //izvad laukumns
        JTextArea outputArea1 = new JTextArea(1, 20);
        outputArea1.setEditable(false);

        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row3.add(new JLabel("Result: "));
        row3.add(new JScrollPane(outputArea1));
        frame.add(row3);

        //poga
        JButton processButton = new JButton("Get Area");
        JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row4.add(processButton);
        frame.add(row4);

        frame.add(new JSeparator());
        //2 klase

        //ievad laukums distanci
        JTextField inputField3 = new JTextField(15);

        JPanel row5 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row5.add(new JLabel("Distance from Sun = "));
        row5.add(inputField3);
        frame.add(row5);

        //ievad laukums apgriezienas dienas
        JTextField inputField4 = new JTextField(15);

        JPanel row6 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row6.add(new JLabel("Revolve days = "));
        row6.add(inputField4);
        frame.add(row6);

        //izvad laukumns
        JTextArea outputArea2 = new JTextArea(2, 50);
        outputArea2.setEditable(false);

        JPanel row7 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row7.add(new JLabel("Result "));
        row7.add(new JScrollPane(outputArea2));
        frame.add(row7);

        //poga
        JButton processButton2 = new JButton("Get circumreference");
        
        JPanel row8 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row8.add(processButton2);
        frame.add(row8);


        //pogas gaidisana   -- 1 klase
        processButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                    double a = Double.parseDouble(inputField1.getText());
                    double b = Double.parseDouble(inputField2.getText());
                    Crectangle rect = new Crectangle(a,b);
                    outputArea1.setText("Area: " + rect.area());
                }
                catch(Exception a){
                    JOptionPane.showMessageDialog(frame, "Invalid input!");
                }
            }
        });

        //pogas gaidisana   -- 2 klase
        processButton2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                    double distance = Double.parseDouble(inputField3.getText());
                    double revolve = Double.parseDouble(inputField4.getText());
                    Earth res = new Earth(distance, revolve);
                    outputArea2.setText(res.show());
                }
                catch(Exception a){
                    JOptionPane.showMessageDialog(frame, "Invalid input!");
                }
            }
        });


        frame.setVisible(true);


    }
}