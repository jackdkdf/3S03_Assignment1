import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;
import java.util.ArrayList;

// We assume that the game state provides us information and status of resources of every player
// Also assume all components such as development cards are implemented

public class RandomCatanAgent implements CatanAgent{
    private int playerId;
    private Random rng;

    public RandomCatanAgent() {
        this.rng = new Random();
    }

    @Override
    public void init(int playerId) {
        this.playerId = playerId;
    }

    @Override
    public Move chooseInitialSettlement(GameState state) {
        List<Move> validMoves = state.getLegalSettlements();
        return validMoves.get(rng.nextInt(validMoves.size()));
    }

    @Override
    public Move chooseInitialRoad(GameState state) {
        List<Move> allRoads = state.getAllRoads();
        return allRoadsget(rng.nextInt(allRoads.size()));
    }

    @Override
    public Map<ResourceType, Integer> chooseDiscard(GameState state, int discardCount) {
        Map<ResourceType, Integer> discardMap = new HashMap<>();
        List<ResourceType> currentResources = state.getPlayerResources(this.playerId);
        
        for (int i = 0; i < discardCount; i++) {
            if (currentResources.isEmpty()) break;
            ResourceType res = currentResources.get(rng.nextInt(currentResources.size()));
            discardMap.put(res, discardMap.getOrDefault(res, 0) + 1);
            currentResources.remove(res);
        }
        return discardMap;
    }

    @Override
    public ResourceType chooseResource(GameState state) {
        ResourceType[] allResources = ResourceType.values();
        return allResources[rng.nextInt(allResources.length)];
    }

    @Override
    public int chooseRobberTarget(GameState state, List<Integer> possibleTargets) {
        return possibleTargets.get(rng.nextInt(possibleTargets.size()));
    }

    @Override
    public DevelopmentCard chooseDevelopmentCard(GameState state) {
        List<DevelopmentCard> cards = state.getPlayableDevCards();
        return cards.get(rng.nextInt(cards.size()));
    }
}
