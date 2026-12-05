import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class GameWindow extends JFrame {
    private Game game;
    private JTextField nameField;
    private JButton newGameButton;
    private JButton exitButton;
    private JButton[] moveButtons;
    private JLabel statusLabel = new JLabel("Press New Game", SwingConstants.CENTER);
    private JLabel humanInfo = new JLabel();
    private JLabel humanLast = new JLabel();
    private JLabel computerInfo = new JLabel();
    private JLabel computerLast = new JLabel();
    private JProgressBar humanHealthBar = new JProgressBar(0, Constants.MAX_HEALTH);
    private JProgressBar humanEnergyBar = new JProgressBar(0, Constants.MAX_ENERGY);
    private JProgressBar computerHealthBar = new JProgressBar(0, Constants.MAX_HEALTH);
    private JProgressBar computerEnergyBar = new JProgressBar(0, Constants.MAX_ENERGY);
    private JTextArea messageArea = new JTextArea(4, 40);

   
    private static final String FONT_NAME = "Segoe UI Light";
    private static final Color BG = new Color(250, 251, 253);
    private static final Color BAR_BG = new Color(238, 242, 247);
    private static final Color BORDER_COLOR = new Color(220, 226, 232);
    private static final Color GREEN = new Color(178, 224, 110);      
    private static final Color BLUE = new Color(135, 200, 240); 
    private Move[] moves = {
        new Attack("Attack", Constants.ATTACK_COST),
        new Shield("Shield", Constants.SHIELD_COST),
        new Repair("Repair", Constants.REPAIR_COST),
        new Recharge("Recharge", Constants.RECHARGE_COST),
    };

    public GameWindow() {
        game = new Game();
        nameField = new JTextField(12);
        newGameButton = new JButton("New Game");
        exitButton = new JButton("Exit");
        moveButtons = new JButton[moves.length];

        Font f = new Font(FONT_NAME, Font.PLAIN, 14);
        Font small = new Font(FONT_NAME, Font.PLAIN, 13);

        for (int i = 0; i < moves.length; i++) {
            moveButtons[i] = new JButton(moves[i].getName() + " (" + moves[i].getEnergyCost() + ")");
            moveButtons[i].setFont(f);
            moveButtons[i].setPreferredSize(new Dimension(140, 36));
            moveButtons[i].setEnabled(false);
            final int idx = i;
            moveButtons[i].addActionListener(e -> onMoveSelected(moves[idx]));
        }
        setTitle("Robot Duel");
        setSize(1280, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        
        JLabel nameLabel = new JLabel("Player Name: ");
        nameLabel.setFont(f);
        nameField.setFont(f);
        newGameButton.setFont(f);
        exitButton.setFont(f);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG);
        JPanel topLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        topLeft.setBackground(BG);
        topLeft.add(nameLabel);
        topLeft.add(nameField);
        topLeft.add(newGameButton);
        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        topRight.setBackground(BG);
        topRight.add(exitButton);
        top.add(topLeft, BorderLayout.WEST);
        top.add(topRight, BorderLayout.EAST);

    
        statusLabel.setOpaque(true);
        statusLabel.setBackground(BAR_BG);
        statusLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 17));
        statusLabel.setBorder(new EmptyBorder(8, 8, 8, 8));

        JPanel north = new JPanel(new BorderLayout());
        north.add(top, BorderLayout.NORTH);
        north.add(statusLabel, BorderLayout.SOUTH);

      
        humanInfo.setFont(f);
        humanLast.setFont(f);
        computerInfo.setFont(f);
        computerLast.setFont(f);
        humanHealthBar.setForeground(GREEN);
        computerHealthBar.setForeground(GREEN);
        humanEnergyBar.setForeground(BLUE);
        computerEnergyBar.setForeground(BLUE);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(BG);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 20, 10, 20);
        center.add(makeCard(humanInfo, humanHealthBar, humanEnergyBar, humanLast), g);
        center.add(makeCard(computerInfo, computerHealthBar, computerEnergyBar, computerLast), g);

       
        messageArea.setEditable(false);
        messageArea.setFont(small);
        messageArea.setBackground(BAR_BG);
        JScrollPane scroll = new JScrollPane(messageArea);
        scroll.setBorder(new LineBorder(BORDER_COLOR));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        buttons.setBackground(BG);
        for (JButton b : moveButtons) {
            buttons.add(b);
        }

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(BG);
        bottom.setBorder(new EmptyBorder(0, 10, 10, 10));
        bottom.add(buttons, BorderLayout.NORTH);
        bottom.add(scroll, BorderLayout.CENTER);

        add(north, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        exitButton.addActionListener(e -> System.exit(0));
        newGameButton.addActionListener(e -> onNewGame());

        setVisible(true);
    }

   
    private JPanel makeCard(JLabel info, JProgressBar health, JProgressBar energy, JLabel last) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
        new LineBorder(BORDER_COLOR),
        new EmptyBorder(14, 18, 14, 18)));
        card.setPreferredSize(new Dimension(320, 270));

        info.setAlignmentX(Component.LEFT_ALIGNMENT);
        health.setAlignmentX(Component.LEFT_ALIGNMENT);
        energy.setAlignmentX(Component.LEFT_ALIGNMENT);
        last.setAlignmentX(Component.LEFT_ALIGNMENT);
        health.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));
        energy.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));

        card.add(info);
        card.add(Box.createVerticalStrut(10));
        card.add(health);
        card.add(Box.createVerticalStrut(8));
        card.add(energy);
        card.add(Box.createVerticalStrut(12));
        card.add(last);
        return card;
    }

    private void onNewGame() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter your name");
            return;
        }
        game.startNewGame(name);
        refreshDisplay();
        messageArea.setText("");
        playComputerTurn();
    }

    private void onMoveSelected(Move move) {
        try {
            game.performMove(game.getHuman(), move);
            messageArea.append(game.getHuman().getName() + " used " + move.getName() + "\n");
        } catch (InvalidMoveException ex) {
            messageArea.append("Error: " + ex.getMessage() + "\n");
            JOptionPane.showMessageDialog(this, ex.getMessage());
            refreshDisplay();
            return;
        }
        refreshDisplay();
        playComputerTurn();
    }

    private void playComputerTurn() {
        if (game.isGameOver() || game.getCurrentPlayer() != game.getComputer()) {
            return;
        }
        ComputerPlayer cp = (ComputerPlayer) game.getComputer();
        Move move = cp.chooseMove(game.getHuman());
        try {
            game.performMove(cp, move);
            messageArea.append(cp.getName() + " used " + move.getName() + "\n");
        } catch (InvalidMoveException ex) {
            messageArea.append("Error: " + ex.getMessage() + "\n");
        }
        refreshDisplay();
    }

    private void refreshDisplay() {
        if (game.getStatus() == GameStatus.NOT_STARTED) {
            for (JButton b : moveButtons) b.setEnabled(false);
            return;
        }
        Player h = game.getHuman();
        Player c = game.getComputer();
        humanInfo.setText(describe(h));
        computerInfo.setText(describe(c));
        humanLast.setText("Last move: " + lastMoveName(h));
        computerLast.setText("Last move: " + lastMoveName(c));

        humanHealthBar.setValue(h.getRobot().getHealth());
        humanEnergyBar.setValue(h.getRobot().getEnergy());
        computerHealthBar.setValue(c.getRobot().getHealth());
        computerEnergyBar.setValue(c.getRobot().getEnergy());

        if (game.isGameOver()) {
            Player w = game.getWinner();
            statusLabel.setText(w == null ? "Draw!" : "Winner: " + w.getName());
        } else {
            statusLabel.setText("Round: " + game.getCurrentRound() + " / " + Constants.MAX_ROUNDS
                    + "  |  Turn: " + game.getCurrentPlayer().getName());
        }

        boolean humanTurn = !game.isGameOver() && game.getCurrentPlayer() == h;
        for (int i = 0; i < moves.length; i++) {
            moveButtons[i].setEnabled(humanTurn && moves[i].isAvailable(h.getRobot()));
        }
    }

  
    private String describe(Player p) {
        Robot r = p.getRobot();
        return "<html>" + p.getName() + "<br>"
                + "Health: " + r.getHealth() + " / " + Constants.MAX_HEALTH + "<br>"
                + "Energy: " + r.getEnergy() + " / " + Constants.MAX_ENERGY + "<br>"
                + "Shield: " + (r.isShielded() ? "Active" : "Inactive")
                + "</html>";
    }

    private String lastMoveName(Player p) {
        return p.getLatestMove() == null ? "-" : p.getLatestMove().getName();
    }
}