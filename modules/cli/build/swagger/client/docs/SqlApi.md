# SqlApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**clearCache**](SqlApi.md#clearCache) | **GET** /management/v1/sql/plan/clear-cache | Invalidates SQL planner cache. |
| [**killQuery**](SqlApi.md#killQuery) | **DELETE** /management/v1/sql/queries/{queryId} | Kill sql query. |
| [**queries**](SqlApi.md#queries) | **GET** /management/v1/sql/queries | Retrieve all running sql queries. |
| [**query**](SqlApi.md#query) | **GET** /management/v1/sql/queries/{queryId} | Retrieve sql query. |


<a id="clearCache"></a>
# **clearCache**
> clearCache(tableNames)

Invalidates SQL planner cache.

Invalidates SQL planner cache records on node that related to provided table names.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.SqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    SqlApi apiInstance = new SqlApi(defaultClient);
    List<String> tableNames = Arrays.asList(); // List<String> | 
    try {
      apiInstance.clearCache(tableNames);
    } catch (ApiException e) {
      System.err.println("Exception when calling SqlApi#clearCache");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **tableNames** | [**List&lt;String&gt;**](String.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully cleared SQL query plan cache. |  -  |

<a id="killQuery"></a>
# **killQuery**
> killQuery(queryId)

Kill sql query.

Kills a specific sql query identified by query id.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.SqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    SqlApi apiInstance = new SqlApi(defaultClient);
    UUID queryId = UUID.randomUUID(); // UUID | The unique identifier of the sql query.
    try {
      apiInstance.killQuery(queryId);
    } catch (ApiException e) {
      System.err.println("Exception when calling SqlApi#killQuery");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **queryId** | **UUID**| The unique identifier of the sql query. | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully killed the sql query. |  -  |
| **404** | Query not found. |  -  |
| **409** | Query is in an illegal state. |  -  |

<a id="queries"></a>
# **queries**
> List&lt;SqlQuery&gt; queries()

Retrieve all running sql queries.

Fetches all running sql queries.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.SqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    SqlApi apiInstance = new SqlApi(defaultClient);
    try {
      List<SqlQuery> result = apiInstance.queries();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling SqlApi#queries");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**List&lt;SqlQuery&gt;**](SqlQuery.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully retrieved all running sql queries. |  -  |

<a id="query"></a>
# **query**
> SqlQuery query(queryId)

Retrieve sql query.

Fetches the current state of a specific sql query.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.SqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    SqlApi apiInstance = new SqlApi(defaultClient);
    UUID queryId = UUID.randomUUID(); // UUID | The unique identifier of the sql query.
    try {
      SqlQuery result = apiInstance.query(queryId);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling SqlApi#query");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **queryId** | **UUID**| The unique identifier of the sql query. | |

### Return type

[**SqlQuery**](SqlQuery.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully retrieved the sql query. |  -  |
| **404** | Query not found. |  -  |

