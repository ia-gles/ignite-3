#include <iostream>
#include <cstring>

#include "library.hpp"
#include "TestFFMClass.hpp"

extern "C" {

TestFFMClass* fn_TestFFMClass_new_int(int value)
{
    setlocale_ffm();
    std::cout << "TestFFMClass Ctor int" << "\n";
    return new TestFFMClass(value);
}

TestFFMClass* fn_TestFFMClass_new_string(const char8_t* opname)
{
    setlocale_ffm();
    std::cout << "TestFFMClass Ctor std::string" << "\n";
    return new TestFFMClass(std::string(reinterpret_cast<const char *>(opname)));
}

void fn_TestFFMClass_delete(TestFFMClass* inst)
{
    std::cout << "TestFFMClass Dtor" << "\n";
    delete inst;
}

int fn_TestFFMClass_getCount(TestFFMClass* inst)
{
    std::cout << "TestFFMClass getCount()" << "\n";
    return inst->getCount();
}

const char8_t* fn_TestFFMClass_getOperationName(TestFFMClass* inst)
{
    const char* cstr = inst->getOperationName().c_str();
    std::cout << "TestFFMClass getOperationName(): " << cstr << "\n";
    return reinterpret_cast<const char8_t*>(cstr);
}

}
