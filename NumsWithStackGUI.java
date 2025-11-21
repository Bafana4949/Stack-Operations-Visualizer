/**
 *
 * @author Bafana Bhuda
 */
package numswithstack;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Stack;

public class NumsWithStackGUI extends JFrame {
    private Stack<Integer> nums;
    private JTextArea displayArea;
    private JLabel statusLabel;
    
    public NumsWithStackGUI() {
        nums = new Stack<>();
        initializeGUI();
    }
    
    private void initializeGUI() {
        setTitle("Stack Operations GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        displayArea = new JTextArea(10, 30);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        
        statusLabel = new JLabel("The Stack is empty. Add elements to the stack");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel buttonPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        
        JButton addDefaultBtn = new JButton("Add Default Numbers");
        JButton showIndexesBtn = new JButton("Show Indexes");
        JButton popBtn = new JButton("Pop Element");
        JButton addNineTenBtn = new JButton("Add 9 & 10");
        JButton showSizeBtn = new JButton("Show Size");
        JButton searchBtn = new JButton("Search 10");
        JButton removeLastBtn = new JButton("Remove Last");
        JButton clearBtn = new JButton("Clear Stack");
        
        addDefaultBtn.addActionListener(e -> addDefaultNumbers());
        showIndexesBtn.addActionListener(e -> showIndexes());
        popBtn.addActionListener(e -> popElement());
        addNineTenBtn.addActionListener(e -> addNineAndTen());
        showSizeBtn.addActionListener(e -> showSize());
        searchBtn.addActionListener(e -> searchTen());
        removeLastBtn.addActionListener(e -> removeLast());
        clearBtn.addActionListener(e -> clearStack());
        
        buttonPanel.add(addDefaultBtn);
        buttonPanel.add(showIndexesBtn);
        buttonPanel.add(popBtn);
        buttonPanel.add(addNineTenBtn);
        buttonPanel.add(showSizeBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(removeLastBtn);
        buttonPanel.add(clearBtn);
        
        add(statusLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void addDefaultNumbers() {
        if (nums.isEmpty()) {
            nums.add(1);
            nums.add(2);
            nums.add(3);
            nums.add(4);
            nums.add(5);
            updateDisplay("The following elements have been added to the stack: " + nums);
            statusLabel.setText("Default numbers added to stack");
        }
    }
    
    private void showIndexes() {
        StringBuilder sb = new StringBuilder();
        for (Integer num : nums) {
            sb.append(num).append(" is at index ").append(nums.indexOf(num)).append("\n");
        }
        if (sb.length() > 0) {
            updateDisplay(sb.toString());
        }
    }
    
    private void popElement() {
        if (!nums.isEmpty()) {
            int popped = nums.pop();
            updateDisplay("The popped number from the top of the stack is " + popped + 
                         "\nThe size of the stack is " + nums.size());
            showIndexes();
        } else {
            updateDisplay("Stack is empty - cannot pop");
        }
    }
    
    private void addNineAndTen() {
        nums.add(9);
        nums.add(10);
        updateDisplay("9 and 10 have been added to the stack");
        showIndexes();
    }
    
    private void showSize() {
        updateDisplay("The size of the stack is " + nums.size());
    }
    
    private void searchTen() {
        if (nums.contains(10)) {
            updateDisplay("10 has been found at position " + (nums.size() - nums.lastIndexOf(10)));
        } else {
            updateDisplay("10 not found in stack");
        }
    }
    
    private void removeLast() {
        if (!nums.isEmpty()) {
            nums.remove(nums.size() - 1);
            updateDisplay("Last element has been removed");
        }
    }
    
    private void clearStack() {
        nums.clear();
        updateDisplay("The stack has been cleared");
        statusLabel.setText("The Stack is empty. Add elements to the stack");
    }
    
    private void updateDisplay(String text) {
        displayArea.setText(text);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NumsWithStackGUI());
    }
}