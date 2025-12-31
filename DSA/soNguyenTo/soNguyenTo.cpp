#include <bits/stdc++.h>
using namespace std;

// bool snt (int n ){ // o(n)
//     int dem=0;
//     for (int i = 1 ; i <=n ; i ++){
//         if(n%i==0) dem++;
//     }
//     if(dem==2 ) return true;
//     else return false;

// }

// thuật toán tối ưu hơn cho bài toán số nguyên tố này:
//  vd: duyệt từ 1->28 , thay vì duyệt từ 1->28 ( 28 vòng lặp ) thì duyệt từ 1->sqrt(28)(5 vòng lặp [lấy số nguyên của căn 28 = 5])

// đề bài là kiểm tra xem nó có phải là THUẦN số nguyên tôs hay không (thuần nguyên tố là số đó là số nguyên tố, tất cả chử số của nó là số nguyên tố  và tổng các chử số trong nó là số nguyên tố)
bool snt(long long n) // ktra phải snt ko
{                     // 1 n
    if (n < 2)
    { // loại bỏ số 0 và 1 vì không phải số nguyên tố
        return false;
    }
    for (int i = 2; i <= sqrt(n); i++)
    {
        if (n % i == 0)
        {
            return false;
        }
    }
    return true;
}

bool checkDigit(long long n) // ktra các chử số trong nó phải là snt hay ko
{                            // checkDigit là check từng chử số
    while (n != 0)
    {
        int digit = n % 10;
        if (snt(digit) == false)
        {
            return false;
        }
        n /= 10; // để khi tách thì chử số đó mất đi
    }
    return true;
}

int sumDigit(long long n)
{
    int sum = 0;
    while (n != 0)
    {
        int digit = n % 10;
        sum += digit;
        n /= 10;
    }
    if (snt(sum) == true)
    {
        return true;
    }
    else
    {
        return false;
    }
}
int main()
{
    int a, b;
    cin >> a >> b;
    int dem = 0;
    for (int i = a; i <= b; i++)
    {
        if (checkDigit(i) == true && snt(i) == true && sumDigit(i) == true)
        {
            dem++;
        }
    }
    cout << dem;
}