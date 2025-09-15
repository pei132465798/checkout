package org.xuyu.check_out.service.Impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.xuyu.check_out.entity.OrderFile;
import org.xuyu.check_out.service.FileService;
@Service
public class FileServiceImpl  implements FileService {
    @Override
    public OrderFile uploadOrderFile(Long orderId, MultipartFile file, String fileType) {
        return null;
    }
}
