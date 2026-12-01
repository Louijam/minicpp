#include <iostream>
#include <list>

int main(){

    constexpr auto lang= "C++";

 std::list<int> numbers = {
        1 + 2 * 3,
        (1 + 2) * 3,
        8 / 4 / 2,
        (8 / 4) / 2,
        8 / (4 / 2),
        7 - 2 - 1,
        7 - (2 - 1),
        -3 * 4,
        -(3 * 4),
        -(1 + 2) * 3
    };

    for (int i : numbers) {
        std::cout << "i = " << i << std::endl;
    }


return 0;




    }