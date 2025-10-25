 class Deck {
 ArrayList cards = new ArrayList<>();
 String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
 String[] ranks = {"2","3","4","5","6","7","8","9","10",
 "Jack","Queen","King","Ace"};
 Deck() {
 for (String suit : suits) {
 for (String rank : ranks) {
 cards.add(new Card(suit, rank));
 }
 }
 }
 void shuffle() {
 Collections.shuffle(cards);
 }
Card drawCard() {
 return cards.remove(0);
 }
 }