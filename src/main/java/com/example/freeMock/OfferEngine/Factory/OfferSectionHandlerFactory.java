//package com.example.freeMock.OfferEngine.Factory;
//
//import com.example.freeMock.OfferEngine.Enums.OfferErrorCode;
//import com.example.freeMock.OfferEngine.Enums.OfferSection;
//import com.example.freeMock.OfferEngine.exceptions.BusinessException;
//import com.example.freeMock.OfferEngine.iFeeEngine.OfferSectionHandler;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Component;
//import org.springframework.util.ObjectUtils;
//
//import java.util.List;
//import java.util.Map;
//import java.util.function.Function;
//import java.util.stream.Collectors;
//
///**
// * Factory class to retrieve the appropriate handler based on offer section type.
// * Automatically discovers all OfferSectionHandler implementations via Spring dependency injection.
// */
//@Slf4j
//@Component
//public class OfferSectionHandlerFactory {
//
//    private final Map<OfferSection, OfferSectionHandler<?>> handlers;
//
//
//    public OfferSectionHandlerFactory(List<OfferSectionHandler<?>> handlerList) {
//        this.handlers = handlerList.stream()
//                .collect(Collectors.toMap(
//                        OfferSectionHandler::supports,
//                        Function.identity()
//                ));
//
//        log.info("Initialized OfferSectionHandlerFactory with {} handlers", handlers.size());
//        handlers.keySet().forEach(section ->
//                log.debug("Registered handler for section: {}", section)
//        );
//    }
//
//    /**
//     * Retrieves the handler for a specific offer section
//     *
//     * @param section The offer section type
//     * @return The corresponding handler
//     * @throws BusinessException if no handler found for the section
//     */
//    @SuppressWarnings("unchecked")
//    public <T> OfferSectionHandler<T> getHandler(OfferSection section) {
//        OfferSectionHandler<?> handler = handlers.get(section);
//
//        if (ObjectUtils.isEmpty(handler)) {
//            log.error("No handler found for section: {}", section);
//            throw new BusinessException(
//                    OfferErrorCode.UNSUPPORTED_SECTION.code(),
//                    OfferErrorCode.UNSUPPORTED_SECTION.message(),
//                    OfferErrorCode.UNSUPPORTED_SECTION.userMessage()
//            );
//        }
//
//        return (OfferSectionHandler<T>) handler;
//    }
//}
