package ChessPieces;

public class Pawn extends Pieces {

    public Pawn(boolean white) {
        super(white);
        this.symbol = (char) (white ? 9817 : 9823);
    }

    @Override
    public boolean isTileValid(int startRank, int startFile, int endRank, int endFile) {
        int fileDiff = Math.abs(endFile - startFile);
        int rankDiff = Math.abs(endRank - startRank);
        boolean atStartingFile = startFile == 1 || startFile == 6;
        boolean movingForward = this.isWhite() ? endFile > startFile : endFile < startFile;

        if (!movingForward) return false;

        boolean straightMove = rankDiff == 0 && ((atStartingFile && fileDiff <= 2) || fileDiff == 1);
        boolean captureMove = rankDiff == 1 && fileDiff == 1;

        return straightMove || captureMove;
    }
    
}
