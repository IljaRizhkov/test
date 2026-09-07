import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Main {

    static void selectionSort(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;

            for (int j = i + 1; j < n; j++) {
                // Update min_idx if a smaller element is found
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }
        int temp = arr[i];
        arr[i] = arr[min_idx];
        arr[min_idx] = temp;
        }
    }

    static String arraytoString(int[] arr){
        StringBuilder sb = new StringBuilder();
        for (int val : arr) {
            sb.append(val).append(" ");
        }
        return sb.toString();
    }

    public static void main(String[] args){

            //Create area
            JFrame frame = new JFrame("Select sort");
            frame.setSize(500, 500);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());
            
            //Input place for array size
            JTextField inputField = new JTextField(10);
            frame.add(new JLabel("Array size: "));
            frame.add(inputField);

            //Output aea
            JTextArea outputArea = new JTextArea(10, 35);
            outputArea.setEditable(false);
            frame.add(new JScrollPane(outputArea));

            //Button
            JButton processButton = new JButton("Create and sort");
            frame.add(processButton);

            // Buttonlistener
            processButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try{
                        int size = Integer.parseInt(inputField.getText());
                        if (size <=1){
                            JOptionPane.showMessageDialog(frame, "Array size must be > 1 to be sorted!");
                            return;
                        }
                        
                        int[] arr = new int[size];
                        for (int i = 0; i < size; i++) {
                            arr[i] = (int) (Math.random() * 101);
                        }

                        String orig = arraytoString(arr);
                        selectionSort(arr);
                        String sorted = arraytoString(arr);

                        outputArea.setText("Original array:\n" + orig + "\nSorted array:\n" + sorted);
                        
                    }
                    catch(Exception a){
                        JOptionPane.showMessageDialog(frame, "Invalid input!");
                    }
                }
            });
            frame.setVisible(true);
    }
}
