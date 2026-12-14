package id.chosschess.backend.model;

public class ChessBoard {
  private Piece[][] board = new Piece[8][8];

  public ChessBoard() {
    initializeBoard();
  }

  private void initializeBoard() {
    PieceType[] backRow = {
      PieceType.ROOK,
      PieceType.KNIGHT,
      PieceType.BISHOP,
      PieceType.QUEEN,
      PieceType.KING,
      PieceType.BISHOP,
      PieceType.KNIGHT,
      PieceType.ROOK
    };

    for (int col = 0; col < 8; col++) {
      board[0][col] = new Piece(backRow[col], PieceColor.BLACK);
      board[1][col] = new Piece(PieceType.PAWN, PieceColor.BLACK);

      board[6][col] = new Piece(PieceType.PAWN, PieceColor.WHITE);
      board[7][col] = new Piece(backRow[col], PieceColor.WHITE);
    }
  }

  public Piece[][] getBoard() {
    return board;
  }

  public void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
    Piece piece = board[fromRow][fromCol];

    board[toRow][toCol] = piece;
    board[fromRow][fromCol] = null;
  }

  public void movePiece(int fromRow, int fromCol, int toRow, int toCol, PieceColor currentTurn) {
    // 1. Validasi koordinat
    if (
      fromRow < 0 || fromRow > 7 ||
      fromCol < 0 || fromCol > 7 ||
      toRow < 0 || toRow > 7 ||
      toCol < 0 || toCol > 7
    ) {
      throw new IllegalArgumentException("Posisi di luar papan!");
    }

    // 2. Ambil bidak dari posisi awal
    Piece piece = board[fromRow][fromCol];

    if (piece == null) {
      throw new IllegalArgumentException("Tidak ada bidak di posisi tersebut!");
    }

    // 3. Validasi giliran
    if (piece.getColor() != currentTurn) {
      throw new IllegalArgumentException("Bukan giliran bidak tersebut!");
    }

    // 4. Validasi tujuan
    Piece target = board[toRow][toCol];

    if (target != null && target.getColor() == currentTurn) {
      throw new IllegalArgumentException("Tidak bisa memakan bidak sendiri!");
    }

    // 5. Pindahkan bidak
    board[toRow][toCol] = piece;
    board[fromRow][fromCol] = null;
  }
}