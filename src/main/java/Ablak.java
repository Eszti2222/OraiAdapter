import javax.swing.*;
import java.awt.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ablak  extends JFrame implements ActionListener{
    public Ablak(){

        this.setTitle("Ablak");
        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        f.setBounds(0,0,320,240);
        //f.setVisible(true);  példányosításnál hivjuk a mainben azért hogy biztosan az utolso legyen

        f.setLayout(new FlowLayout());

        JButton b = new JButton("bezár");

        add(b);

        //f.revalidate();

        b.addActionListener(this);

//        b.addActionListener(new ActionListener(e) {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                f.dispose(); //ha nincs EXIT_ON_CLOSE
//                System.exit(0);
//            }
//        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
