#include <string>
#include "library.hpp"

int main ( void )
{
    long l = print_value(123456);
    long k = print_string("TEST FFM API!");

    TestFFMClass *ffmObject1 = fn_TestFFMClass_new_int(100000);
    TestFFMClass *ffmObject2 = fn_TestFFMClass_new_string("SQL OP");

    int c = fn_TestFFMClass_getCount(ffmObject1);
    std::string s = fn_TestFFMClass_getOperationName(ffmObject1);

    int d = fn_TestFFMClass_getCount(ffmObject2);
    std::string t = fn_TestFFMClass_getOperationName(ffmObject2);

    fn_TestFFMClass_delete(ffmObject1);
    fn_TestFFMClass_delete(ffmObject2);

    return 0;
}
