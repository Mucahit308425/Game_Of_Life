package it.polito.extgol;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.EntityManager;

public class GameRepository extends GenericExtGOLRepository <Game, Long>{

    public GameRepository()  { super(Game.class);  }

    // Simulating the database with in-memory storage
    private final Map<Long, Game> games = new HashMap<>();
    private long idCounter = 1;

    /**
     * Adds or updates a game in the repository.
     */
    public void save(Game game) {
        if (game.getId() == null) {
            // Assign a new ID
            try {
                var idField = Game.class.getDeclaredField("id");
                idField.setAccessible(true);
                idField.set(game, idCounter++);
            } catch (Exception e) {
                throw new RuntimeException("Failed to set game ID", e);
            }
        }
        games.put(game.getId(), game);
    }

    /**
     * Loads a Game by its ID, including board, generations, and events.
     *
     * @param id The game ID
     * @return The Game, or null if not found
     */
    public Game load(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Game game = em.find(Game.class, id);
        return game;
    }

    /**
     * Deletes a Game by ID.
     */
    public void delete(Long id) {
        games.remove(id);
    }

    /**
     * Returns all stored games.
     */
    public Map<Long, Game> getAll() {
        return games;
    }
}
