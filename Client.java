import java.net.Socket;
import java.io.*;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.BorderLayout;
public class Client extends JFrame {
    Socket socket;
    BufferedReader br;
    PrintWriter out;

    //declare components
    private JLabel heading = new JLabel("Client Area");
    private JTextArea messageArea = new JTextArea();
    private JTextField messageInput = new JTextField();
    private Font font = new Font("Roboto", Font.PLAIN, 20);

    //constructor
    public Client() {

        try {
            System.out.println("sending request to server");
            this.socket = new Socket("127.0.0.1", 7777);
            System.out.println("connection done");
            this.br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new PrintWriter(socket.getOutputStream());
            createGUI();
            handleEvents();
             startReading(this.br);
            // startWriting(this.out);
        } catch (Exception e) {
            //  e.printStackTrace();
        }
    }

    private void handleEvents() {
        messageInput.addKeyListener(new KeyListener() {

            @Override
            public void keyTyped(KeyEvent e) {
            }

            @Override
            public void keyPressed(KeyEvent e) {
            }

            @Override
            public void keyReleased(KeyEvent e) {
                System.out.println("key released " + e.getKeyCode());
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    System.out.println("you have pressed enter button");
                    String contentToSend = messageInput.getText();
                    messageArea.append("Me: " + contentToSend + "\n");
                    out.println(contentToSend);
                    out.flush();
                    messageInput.setText("");
                    messageInput.requestFocus();
                }
            }
        });
    }

    private void createGUI() {
        //gui code
        this.setTitle("Client Messenger[END]");
        this.setSize(600, 800);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        // coding for component
        heading.setFont(font);
        messageArea.setFont(font);
        messageInput.setFont(font);
        //frame layout
        heading.setIcon(new ImageIcon("clogi.png.jfif"));
        heading.setHorizontalTextPosition(SwingConstants.CENTER);
            heading.setVerticalTextPosition(SwingConstants.BOTTOM);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        messageArea.setEditable(false);
        messageInput.setHorizontalAlignment(SwingConstants.CENTER);

    
        //messageArea.setEditable(false);
      //  messageInput.setHorizontalAlignment(JTextField.CENTER);

        // adding components to frame
        this.setLayout(new BorderLayout());
        JScrollPane scrollPane = new JScrollPane(messageArea);
        this.add(scrollPane, BorderLayout.CENTER);
        this.add(heading, BorderLayout.NORTH);
        this.add(messageInput, BorderLayout.SOUTH);

        this.setVisible(true);
    }
    
    //method to start reading
    public void startReading(BufferedReader br) {
        Runnable r1 = () -> {
            System.out.println("reader started..");
            try {
                while (true) {
                    String msg = br.readLine();
                    if (msg.equals("exit")) {
                        System.out.println("server terminated the chat");
                        JOptionPane.showMessageDialog(this, "server terminated the chat");
                        messageInput.setEnabled(false);
                        socket.close();
                        break;
                    }
                    //  System.out.println("server: " + msg);
                  messageArea.append("server: " + msg + "\n");
                }
            } catch (Exception e) {
                //  e.printStackTrace();
                System.out.println("connection is closed");

            }
        };
        new Thread(r1).start();
    }

    
    public static void main(String[] args) {
        System.out.println("this is client..");
        new Client();
    }
}
