package pers.taoyao.hot100.graph;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/11/12
 * @Version v1.0
 * @description
 */
public class P207 {

    List<List<Integer>> edgeList = new ArrayList<>();
    int[] visited;
    boolean valid = true;

    public boolean canFinishDfs(int numCourses, int[][] prerequisites) {
        for (int i = 0; i < numCourses; i++) {
            edgeList.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            edgeList.get(prerequisite[1]).add(prerequisite[0]);
        }
        visited = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (visited[i] == 0) {
                dfs(i);
            }
        }
        return valid;
    }

    private void dfs(int u) {
        visited[u] = 1;
        for (Integer course : edgeList.get(u)) {
            if (visited[course] == 0) {
                dfs(course);
            }
            if (visited[course] == 1) {
                valid = false;
                return;
            }
            if (!valid) {
                return;
            }
        }
        visited[u] = 2;
    }

    Map<Integer, Queue<Integer>> mp = new HashMap<>();
    Queue<Integer> queue = new ArrayDeque<>();
    int[] flag = new int[2005];

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        for (int i = 0; i < prerequisites.length; i++) {
            flag[prerequisites[i][0]]++;
            Queue<Integer> q;
            if (mp.containsKey(prerequisites[i][1])) {
                q = mp.get(prerequisites[i][1]);
            } else {
                q = new ArrayDeque<>();
            }
            q.offer(prerequisites[i][0]);
            mp.put(prerequisites[i][1], q);
        }
        // 从每个入度为 0 起点
        for (int i = 0; i < numCourses; i++) {
            if (flag[i] == 0) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            Integer course = queue.poll();
            Queue<Integer> courseQueue = mp.get(course);
            while (courseQueue != null && !courseQueue.isEmpty()) {
                Integer c = courseQueue.poll();
                flag[c]--;
                if (flag[c] == 0) {
                    queue.offer(c);
                }
            }
        }
        for (int i = 0; i < numCourses; i++) {
            if (flag[i] > 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int numCourses = 2;
        int[][] prerequisites = {{1,0},{0,1}};
        P207 p207 = new P207();
        p207.canFinish(numCourses, prerequisites);
    }
}
