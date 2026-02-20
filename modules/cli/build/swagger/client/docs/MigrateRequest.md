

# MigrateRequest

Migrate nodes to new cluster.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**cmgNodes** | **List&lt;String&gt;** | Names of the CMG node names. |  [optional] |
|**metaStorageNodes** | **List&lt;String&gt;** | Names of the Metastorage node names. |  [optional] |
|**version** | **String** | Ignite version. |  [optional] |
|**clusterId** | **UUID** | ID of the cluster. |  [optional] |
|**clusterName** | **String** | Name of the cluster. |  [optional] |
|**formerClusterIds** | **List&lt;UUID&gt;** | IDs the cluster had before. If CMG/Metastorage group were never repaired, this is null. |  [optional] |



