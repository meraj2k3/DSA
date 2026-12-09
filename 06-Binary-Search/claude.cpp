#include<iostream>
#include<vector>
using namespace std;

int binarySearch(const vector<int>& arr, int key) {
    // your code here
    int left = 0, right = arr.size()-1;
    while(left <= right){
        int mid = left + (right-left)/2;
        if(arr[mid] == key) {
            return mid;
        }
        else if(arr[mid] < key) {
            left = mid+1;
        }
        else {
            right = mid-1;
        }
    }
    return -1;
}

int main(){
    vector<int> arr = {1,2,2,2,3};
    int n = sizeof(arr);
    int index = binarySearch(arr, n);
    if(index == -1) {
        cout<<"Element not found"<<endl;
    }
    else {
        cout<<"Element found at index "<<index<<endl;
    }
}