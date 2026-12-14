package id.chosschess.backend.model;

import java.util.UUID;

public class ChessGame {
  private ChessBoard board = new ChessBoard();
  private String id;
  private String whitePlayer;
  private String blackPlayer;
  private PieceColor currentTurn = PieceColor.WHITE;

  public ChessGame(String whitePlayer, String blackPlayer) {
    this.id = UUID.randomUUID().toString();
    this.whitePlayer = whitePlayer;
    this.blackPlayer = blackPlayer;
  }

  public ChessBoard getBoard() {
    return board;
  }

  public String getId() {
    return id;
  }

  public String getWhitePlayer() {
    return whitePlayer;
  }

  public String getBlackPlayer() {
    return blackPlayer;
  }

  public PieceColor getCurrentTurn() {
    return currentTurn;
  }

  public void setCurrentTurn(PieceColor currentTurn) {
    this.currentTurn = currentTurn;
  }
}