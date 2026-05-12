class Main {
  public static void main(String[] args) {
    String[] vertices = {
      "Liberal Arts",
      "Student Services",
      "Health Careers & Sciences",
      "Health Technologies Center",
      "Recreation Center",
      "Technology Learning Center",
      "Business & Technology",
      "Theatre"
    };

    int[][] edges = {
      {0, 1}, {1, 0},
      {0, 7}, {7, 0},
      {0, 6}, {6, 0},

      {1, 2}, {2, 1},
      {1, 5}, {5, 1},
      {1, 6}, {6, 1},

      {2, 3}, {3, 2},
      {2, 4}, {4, 2},

      {4, 5}, {5, 4},


      {6, 7}, {7, 6}
    };

    UnweightedGraph<String> graph = new UnweightedGraph<>(vertices, edges);

    UnweightedGraph<String>.SearchTree dfs = graph.dfs(6);

    System.out.println("DFS Search Order:");
    for (int index : dfs.getSearchOrder()) {
      System.out.print(graph.getVertex(index) + " ");
    }

    System.out.println("\n\nParent-Child Relationships:");
    for (int i = 0; i < graph.getSize(); i++) {
      if (dfs.getParent(i) != -1) {
        System.out.println(graph.getVertex(dfs.getParent(i)) + " -> " + graph.getVertex(i));
      }
    }

    System.out.println();
    dfs.printPath(3);

    System.out.println();
    dfs.printPath(1);

    System.out.println();
    dfs.printPath(4);

    System.out.println();
    dfs.printTree();
  }
}