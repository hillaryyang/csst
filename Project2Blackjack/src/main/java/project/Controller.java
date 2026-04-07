package project;

import java.util.Random;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class Controller {
    @FXML
    private HBox dealerHand, playerHand;
    @FXML
    private Label dealerScore, playerScore, dealerValue, playerValue, outcome;
    @FXML
    private Button playButton, hitButton, standButton;
    @FXML
    private ImageView logo;
        
    Random random = new Random();
    private Player player, dealer;

    @FXML
    void deal(ActionEvent event) {
        int index = random.nextInt(Card.FACES.length);
        String randomFace = Card.FACES[index];

        /*Card newCard = new Card(randomFace);
        cardView.getChildren().add(newCard);
        System.out.println(newCard.valueOf());*/
    }

    public void initialize() {
        player = new Player();
        dealer = new Player();

        dealerScore.setText("Dealer Score: 0");
        playerScore.setText("Player Score: 0");

        hitButton.setVisible(false);
        standButton.setVisible(false);
    }

    public void updateHand(Player p, HBox handBox, Label handValue) {
        handBox.getChildren().add(p.getHand().getLast());
        handValue.setText("Value: " + p.valueOfHand());
    }

    @FXML
    public void hit(ActionEvent event) {
        player.hit();
        updateHand(player, playerHand, playerValue);
        if (player.busted()) endGame();
    }

    @FXML
    public void stand(ActionEvent event) {
        // System.out.println("Dealer's hand value: " + dealer.valueOfHand());
        while (dealer.stand(player.valueOfHand()) && !dealer.busted()) {
            dealer.hit();
            updateHand(dealer, dealerHand, dealerValue);
        }

        endGame();
    }

    @FXML
    public void startGame(ActionEvent event) {
        hitButton.setVisible(true);
        standButton.setVisible(true);
        playButton.setVisible(false);

        Deck deck = new Deck();
        deck.reset();

        dealerHand.getChildren().clear();
        playerHand.getChildren().clear();   
        player.clearHand();
        dealer.clearHand();

        player.deck = deck;
        dealer.deck = deck;

        dealer.hit();
        updateHand(dealer, dealerHand, dealerValue);

        dealerValue.setText("Value: " + dealer.valueOfHand());
        playerValue.setText("Value: " + player.valueOfHand());
        outcome.setText("");
    }
    
    public void endGame() {
        if (player.busted() && !dealer.busted()) {
            outcome.setText("Dealer wins!");
            dealer.wins++;
            dealerScore.setText("Dealer Score: " + dealer.wins);
        }
        else if (!player.busted() && dealer.busted()) {
            outcome.setText("Player wins!");
            player.wins++;
            playerScore.setText("Player Score: " + player.wins);
        }
        else if (!player.busted() && !dealer.busted()) {
            if (player.valueOfHand() < dealer.valueOfHand()) {
                outcome.setText("Dealer wins!");
                dealer.wins++;
                dealerScore.setText("Dealer Score: " + dealer.wins);
            }
            else if (player.valueOfHand() > dealer.valueOfHand()) {
                outcome.setText("Player wins!");
                player.wins++;
                playerScore.setText("Player Score: " + player.wins);
            }
            else outcome.setText("It's a tie!");
        }

        hitButton.setVisible(false);
        standButton.setVisible(false);  
        playButton.setVisible(true);
    }
}
