#include <string>
#include <iostream>
#include <locale>
#include <clocale>

class TestFFMClass
{
private:
    int member_;
    std::string operation_;

public:
    void setlocale()
    {
        std::setlocale(LC_ALL, "en_US.UTF-8"); // for C and C++ where synced with stdio
        std::locale::global(std::locale("en_US.UTF-8")); // for C++
        std::cout.imbue(std::locale());
    }

    TestFFMClass(int value) : member_(value), operation_("null") 
    {
        setlocale();
        std::cout << "CTOR: "  << member_ << " : " << operation_ << "\n";
    }

    TestFFMClass(std::string opname) : member_(-1), operation_(opname) 
    {
        setlocale();
        std::cout << "CTOR: "  << member_ << " : " << operation_ << "\n";
    }

    int getCount()
    {
        return member_;
    }

    std::string getOperationName()
    {
        return operation_;
    }
};