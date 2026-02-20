#ifndef LIB_HPP_INCLUDED
#define LIB_HPP_INCLUDED

#include <string>

void setlocale_ffm();

#ifdef __cplusplus
   extern "C" {
#endif

long print_value(int x);
long print_string(const char* str);

typedef struct TestFFMClass TestFFMClass;

TestFFMClass* fn_TestFFMClass_new_int(int value);
TestFFMClass* fn_TestFFMClass_new_string(const char8_t* operation_name);
void fn_TestFFMClass_delete(TestFFMClass*);
int fn_TestFFMClass_getCount(TestFFMClass*);
const char8_t* fn_TestFFMClass_getOperationName(TestFFMClass*);

#ifdef __cplusplus
   }
#endif

#endif /* LIB_HPP_INCLUDED */
