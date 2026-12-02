class Solution {
    public String[] getFolderNames(String[] names) {
        HashMap<String,Integer> map=new HashMap<>();
        String[] res=new String[names.length];

        for(int i=0;i<names.length;i++){
            String name=names[i];

            if(!map.containsKey(name)){
                map.put(name,1);
                res[i]=name;
            }else{
                int k=map.get(name);
                String newn=name+"("+k+")";

                while(map.containsKey(newn)){
                    k++;
                    newn=name+"("+k+")";
                }
                map.put(name,k+1);
                map.put(newn,1);
                res[i]=newn;
                

                
            }
        }
        return res;
        
    }
}