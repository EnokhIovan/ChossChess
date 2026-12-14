package id.chosschess.backend.model;

public class MoveRequest {
  private int fromRow;
  private int fromCol;
  private int toRow;
  private int toCol;

  public int getFromRow() {
    return fromRow;
  }

  public int getFromCol() {
    return fromCol;
  }

  public int getToRow() {
    return toRow;
  }

  public int getToCol() {
    return toCol;
  }

  public void setFromRow(int fromRow) {
    this.fromRow = fromRow;
  }

  public void setFromCol(int fromCol) {
    this.fromCol = fromCol;
  }

  public void setToRow(int toRow) {
    this.toRow = toRow;
  }

  public void setToCol(int toCol) {
    this.toCol = toCol;
  }
}