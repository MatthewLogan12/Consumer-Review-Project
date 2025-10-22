class ReviewRunner {
  public static void main(String[] args) 
  {
    // test totalSentiment on simpleReview.txt
    double total = Review.totalSentiment("simpleReview.txt");
    System.out.println(total);
  }
}