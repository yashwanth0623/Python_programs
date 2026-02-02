import numpy as np
scores = np.array([
    [85, 78, 92, 88, 76],  # Student 1
    [72, 84, 89, 91, 80],  # Student 2
    [89, 90, 94, 87, 88],  # Student 3
    [76, 85, 80, 83, 79],  # Student 4
    [90, 88, 85, 92, 91],  # Student 5
])
totalscore=np.sum(scores,axis=1)
averagescore=np.mean(scores,axis=1)
hscoreridx=np.argmax(totalscore)
hscorertotal=totalscore[hscoreridx]

avgofsub=np.mean(scores,axis=0)
havgsubidx=np.argmax(avgofsub)
havgsubtotal=avgofsub[havgsubidx]

print(scores)
print(f"total={totalscore}")
print(f"")