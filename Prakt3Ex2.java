import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class quicksort{

    static String arraytoString(int[] arr){
        StringBuilder sb = new StringBuilder();
        for (int val : arr){
            sb.append(val).append(" ");
        }
        return sb.toString();
    }

        static void quickSort(int[] arr, int left, int right){
            if (left >= right) return;
        
            int pivotIndex = (left + right) / 2;
            int pivotValue = arr[pivotIndex];
        
            int i = left;
            int j = right;
        
            while (i <= j) {
        
                while (i <= j && arr[i] < pivotValue) i++;
                while (i <= j && arr[j] > pivotValue) j--;
        
                if (i <= j) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
        
                    i++;
                    j--;
                }
            }
        
            quickSort(arr, left, j);
            quickSort(arr, i, right);
        }
        

    public static void main(String[] args){

        //Create area
        JFrame frame = new JFrame("Quick sort");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        
        //Input place for array size
        JTextField inputField = new JTextField(10);
        frame.add(new JLabel("Array size: "));
        frame.add(inputField);

        //Output area
        JTextArea outputArea = new JTextArea(10, 35);
        outputArea.setEditable(false);
        frame.add(new JScrollPane(outputArea));

        //Button
        JButton processButton = new JButton("Create and sort");
        frame.add(processButton);

        //Button listener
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
                    quickSort(arr, 0, arr.length - 1);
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