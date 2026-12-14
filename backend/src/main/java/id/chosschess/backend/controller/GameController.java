package id.chosschess.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import id.chosschess.backend.model.ChessGame;
import id.chosschess.backend.model.PieceColor;
import id.chosschess.backend.service.GameService;

@RestController
@RequestMapping("/api/games")
public class GameController {
  private final GameService gameService;
  private PieceColor currentTurn = PieceColor.WHITE;

  public GameController(GameService gameService) {
    this.gameService = gameService;
  }

  @PostMapping
  public ChessGame createGame(
      @RequestParam String whitePlayer,
      @RequestParam String blackPlayer
  ) {
    return gameService.createGame(whitePlayer, blackPlayer);
  }

  @GetMapping("/{id}")
  public ChessGame getGame(@PathVariable String id) {
    ChessGame game = gameService.getGame(id);

    if (game == null) {
      throw new ResponseStatusException(
        HttpStatus.NOT_FOUND,
        "Game not found"
      );
    }

    return game;
  }

  public PieceColor getCurrentTurn() {
    return currentTurn;
  }

  public void setCurrentTurn(PieceColor currentTurn) {
    this.currentTurn = currentTurn;
  }


}