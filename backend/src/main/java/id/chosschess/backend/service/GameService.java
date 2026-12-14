package id.chosschess.backend.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import id.chosschess.backend.model.ChessGame;

@Service
public class GameService {
  private final Map<String, ChessGame> games = new HashMap<>();

  public ChessGame createGame(String whitePlayer, String blackPlayer) {
    ChessGame game = new ChessGame(whitePlayer, blackPlayer);

    games.put(game.getId(), game);

    return game;
  }

  public ChessGame getGame(String id) {
    return games.get(id);
  }
}