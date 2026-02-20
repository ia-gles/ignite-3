

# RestartPartitionsRequest

restart partitions configuration.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**nodeNames** | **List&lt;String&gt;** | Names specifying nodes to restart partitions. Case-sensitive. If empty/omitted, partitions on all nodes are restarted. |  [optional] |
|**zoneName** | **String** | Name of the zone to restart partitions of. Without quotes, case-sensitive. |  [optional] |
|**partitionIds** | **List&lt;Integer&gt;** | IDs of partitions to restart. If empty/omitted, all partitions will be restarted. |  [optional] |
|**tableName** | **String** | Fully-qualified name of the table to restart partitions of. |  [optional] |



