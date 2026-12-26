class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> a=new ArrayList<>();
        HashMap<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            int x=bulbs.get(i);
            if(!m.containsKey(x))
            m.put(x,1);
            else
            m.put(x,m.get(x)+1);
        }
        for(int v:m.keySet()){
            if(m.get(v)%2!=0)
            a.add(v);
        }
        Collections.sort(a);
        return a;
    }
}