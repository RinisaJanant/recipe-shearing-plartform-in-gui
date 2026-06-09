public class Review {
    private String reviewerName;
    private String comment;
    private int ratingStars;
public Review(String reviewerName, String comment, int ratingStars) {
    this.reviewerName = reviewerName;
    this.comment = comment;
    this.ratingStars = ratingStars;
}
public Review() {
}
    public String getReviewerName() {
        return reviewerName;
    }

    public void setReviewerName(String reviewerName) {
        this.reviewerName = reviewerName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getRatingStars() {
        return ratingStars;
    }

    public void setRatingStars(int ratingStars) {
        this.ratingStars = ratingStars;
    }
}