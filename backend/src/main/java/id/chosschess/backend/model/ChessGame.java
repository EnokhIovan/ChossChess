package id.chosschess.backend.model;

import java.util.UUID;

public class ChessGame {
  private String id;
  private String whitePlayer;
  private String blackPlayer;

  public ChessGame(String whitePlayer, String blackPlayer) {
    this.id = UUID.randomUUID().toString();
    this.whitePlayer = whitePlayer;
    this.blackPlayer = blackPlayer;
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
}