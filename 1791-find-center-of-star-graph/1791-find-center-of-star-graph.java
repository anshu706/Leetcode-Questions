class Solution {
    public class Graph{
	HashMap<Integer,HashSet<Integer>>map;
	public Graph(int v) {
		map=new HashMap<>();
		for(int i=1;i<=v;i++) {
			map.put(i, new HashSet<>());
		}
	}
	public void AddEdge(int v1,int v2) {
		map.get(v1).add(v2);
		map.get(v2).add(v1);
	}
    
	public int Centre() {
		for(int key:map.keySet()) {
			if(map.get(key).size()==map.size()-1) {
				return key;
				
			}
			
		}
		return -1;
		
	}
    }
    public int findCenter(int[][] edges) {
        	Graph g=new Graph(edges.length+1);
		for (int []e:edges) {
			g.AddEdge(e[0],e[1]);
		}
		return g.Centre();
    }
}