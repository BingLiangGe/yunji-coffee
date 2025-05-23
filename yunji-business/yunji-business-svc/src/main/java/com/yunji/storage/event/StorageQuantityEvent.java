package com.yunji.storage.event;

import com.yunji.storage.dto.StorageProductDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StorageQuantityEvent {
    private Long belongId;
    private List<StorageProductDTO> detailList;
}
