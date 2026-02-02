import numpy as np
def cal(array):
    rowsum=np.sum(array,axis=1)
    rowmean=np.mean(array,axis=1)
    rowstd=np.std(array,axis=1)

    colsum=np.sum(array,axis=0)
    colmean=np.mean(array,axis=0)
    colstd=np.std(array,axis=0)
    return rowsum,rowmean,rowstd,colsum,colmean,colstd
rows=int(input("Enter no. of rows:"))
cols=int(input("Enter no. of cols:"))       
data=[]
print("Enter data row wise:")
for i in range(rows):
    row=list(map(float,input(f"Rows:{i+1}: ").split()))
    data.append(row)
array=np.array(data)
rowsum,rowmean,rowstd,colsum,colmean,colstd=cal(array)
print("Row")
for i in range(rows):
    print(f"\t{i+1}\t{rowsum[i]}\t{rowmean[i]}\t{rowstd[i]}")
print("Cols")
for j in range(cols):
    print(f"\t{i+1}\t{colsum[i]}\t{colmean[i]}\t{colstd[i]}")
