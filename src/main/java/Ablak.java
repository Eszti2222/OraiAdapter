import javax.swing.*;
import java.awt.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ablak  extends JFrame implements ActionListener{
    public Ablak(){

        pirvate JButton b1, b2;

        this.setTitle("Ablak");
        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        f.setBounds(0,0,320,240);
        //f.setVisible(true);  példányosításnál hivjuk a mainben azért hogy biztosan az utolso legyen

        f.setLayout(new FlowLayout());

        b1 = new JButton("bezár");
        //b1.setActionCommand("bez");
        b1.putClientProperty("b1", "kilepes");


        b2 = new JButton("megnyit");
       // b2.setActionCommand("nyit");
        b1.putClientProperty("b2", "megnyitas");

        add(b1);
        add(b2);

        //f.revalidate();

        b1.addActionListener(this);
        b2.addActionListener(this);

//        b.addActionListener(new ActionListener(e) {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                f.dispose(); //ha nincs EXIT_ON_CLOSE
//                System.exit(0);
//            }
//        });
    }

    public void kilepes(){
        dispose(); //ha nincs EXIT_ON_CLOSE
        System.exit(0);
    }

    public void megnyitas(){
        System.out.println("megnyitás folyamatban...");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj = e. getSource();
        String fv = "";
        if (obj instanceof JButton)

        switch (e.getActionCommand()){
            case "bez":
                kilepes();break;
            case "nyit":
                megnyitas();break;
        }

    }
}
