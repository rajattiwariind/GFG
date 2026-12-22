class Solution:
    def pointCounts(self, n: int, intervals: list[list[int]]) -> list[int]:
        ret=[0]*n
        for u,v,c in intervals:
            ret[u]+=c
            if v+1<n:
                ret[v+1]-=c
        for ix in range(1,n):
            ret[ix]+=ret[ix-1]
        return ret