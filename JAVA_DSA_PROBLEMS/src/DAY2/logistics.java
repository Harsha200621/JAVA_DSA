package DAY2;

import java.util.*;

class Route {
    int src, dest, dist;

    Route(int s, int d, int dis) {
        src = s;
        dest = d;
        dist = dis;
    }
}

public class logistics {

    public static void analyzeRoutes(List<Route> routes) {

        int n = routes.size();

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sum = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (Route r : routes) {
            int d = r.dist;

            min = Math.min(min, d);
            max = Math.max(max, d);
            sum += d;

            map.put(r.src, map.getOrDefault(r.src, 0) + 1);
            map.put(r.dest, map.getOrDefault(r.dest, 0) + 1);
        }

        double avg = (double) sum / n;

        int countAboveAvg = 0;
        for (Route r : routes) {
            if (r.dist > avg) {
                countAboveAvg++;
            }
        }

        System.out.println("Shortest: " + min);
        System.out.println("Longest: " + max);
        System.out.println("Total: " + sum);
        System.out.println("Average: " + avg);
        System.out.println("Above Avg Count: " + countAboveAvg);

        System.out.println("City Connections:");
        for (int city : map.keySet()) {
            System.out.println("City " + city + " -> " + map.get(city));
        }
    }

    public static void main(String[] args) {

        List<Route> routes = new ArrayList<>();

        routes.add(new Route(0, 1, 10));
        routes.add(new Route(0, 2, 25));
        routes.add(new Route(1, 2, 15));
        routes.add(new Route(1, 3, 30));
        routes.add(new Route(2, 3, 20));

        analyzeRoutes(routes);
    }
}