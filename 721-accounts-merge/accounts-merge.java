class Solution {
     static class DSU {
        int[] parent;
        int[] size;

        public DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int i) {
            if (parent[i] != i) {
                parent[i] = find(parent[i]); // Path compression
            }
            return parent[i];
        }

        public void union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                // Attach smaller tree under larger tree
                if (size[rootI] < size[rootJ]) {
                    parent[rootI] = rootJ;
                    size[rootJ] += size[rootI];
                } else {
                    parent[rootJ] = rootI;
                    size[rootI] += size[rootJ];
                }
            }
        }
    } 
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DSU dsu = new DSU(n);
        Map<String, Integer> emailToAccId = new HashMap<>();

        for (int accId = 0; accId < n; accId++) {
            List<String> account = accounts.get(accId);
            for (int j = 1; j < account.size(); j++) {
                String email = account.get(j);
                if (emailToAccId.containsKey(email)) {
                    dsu.union(accId, emailToAccId.get(email));
                } else {
                    emailToAccId.put(email, accId);
                }
            }
        }

        Map<Integer, List<String>> mergedEmails = new HashMap<>();
        for (Map.Entry<String, Integer> entry : emailToAccId.entrySet()) {
            String email = entry.getKey();
            int rootId = dsu.find(entry.getValue());
            mergedEmails.computeIfAbsent(rootId, k -> new ArrayList<>()).add(email);
        }

        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> entry : mergedEmails.entrySet()) {
            int rootId = entry.getKey();
            List<String> emails = entry.getValue();
            Collections.sort(emails);

            List<String> accountInfo = new ArrayList<>();
            accountInfo.add(accounts.get(rootId).get(0)); 
            accountInfo.addAll(emails);
            result.add(accountInfo);
        }

        return result;
    }
}