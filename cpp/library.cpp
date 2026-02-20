#include "library.hpp"
#include <iostream>
#include <locale>
#include <clocale>

void setlocale_ffm()
{
    std::setlocale(LC_ALL, ""); // for C and C++ where synced with stdio
    std::locale::global(std::locale("")); // for C++
    std::cout.imbue(std::locale());
}

long print_value( int x )
{
    std::cout << x << "\n";
    return -1l;
}

long print_string(const char* str)
{
    std::cout << std::string(str) << "\n";
    return -1l;
}