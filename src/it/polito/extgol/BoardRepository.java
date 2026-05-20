package it.polito.extgol;

import jakarta.persistence.EntityManager;

public class BoardRepository extends GenericExtGOLRepository<Board, Long>{
    
    public BoardRepository() {
        super(Board.class);
    }

    public Board load(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Board board = em.find(Board.class, id);
        
        if (board != null) {
            for (Tile tile : board.getTiles()) {
                tile.getCell();
            }
        }
        return board;
    }


}
