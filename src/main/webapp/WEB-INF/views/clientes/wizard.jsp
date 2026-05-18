<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>SIACRE - Registro de Cliente</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
</head>
<body class="sin-header">
    <div class="wizard-container">
        <div class="wizard-steps">
            <div class="step active" data-step="1">
                <div class="step-label">Datos Cliente</div>
            </div>
            <div class="step" data-step="2">
                <div class="step-label">Info Empresarial</div>
            </div>
            <div class="step" data-step="3">
                <div class="step-label">Financiero Año 1</div>
            </div>
            <div class="step" data-step="4">
                <div class="step-label">Financiero Año 2</div>
            </div>
        </div>
        
        <form id="wizardForm" action="${pageContext.request.contextPath}/clientes/guardar_completo" method="post">
            <input type="hidden" name="jsonData" id="jsonData">
            
            <!-- Panel 1 -->
            <div id="panel-1" class="wizard-step" style="display: block;">
                <div class="form-section">
                    <h3>Datos del Cliente</h3>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Tipo Documento:</label>
                            <select name="tipo_documento" class="step1-input">
                                <option value="">Seleccione</option>
                                <option value="TI">Tarjeta Identidad</option>
                                <option value="CC">Cédula Ciudadanía</option>
                                <option value="CE">Cédula Extranjería</option>
                                <option value="PT">Pasaporte</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="required">Número Documento:</label>
                            <input type="number" name="documento" class="step1-input">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Nombres:</label>
                            <input type="text" name="nombres" class="step1-input">
                        </div>
                        <div class="form-group">
                            <label class="required">Apellidos:</label>
                            <input type="text" name="apellidos" class="step1-input">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Correo:</label>
                            <input type="email" name="correo" class="step1-input">
                        </div>
                        <div class="form-group">
                            <label class="required">Teléfono:</label>
                            <input type="text" name="telefono" class="step1-input">
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Panel 2 -->
            <div id="panel-2" class="wizard-step" style="display: none;">
                <div class="form-section">
                    <h3>Información Empresarial</h3>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Tipo de Persona:</label>
                            <select name="tipoPersona" class="step2-input">
                                <option value="">Seleccione</option>
                                <option value="natural">Persona Natural</option>
                                <option value="juridica">Persona Jurídica</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="required">Sector:</label>
                            <select name="sector" class="step2-input">
                                <option value="">Seleccione</option>
                                <option value="oil">Oil & Gas</option>
                                <option value="agricultura">Agricultura</option>
                                <option value="comercio">Comercio</option>
                                <option value="banca">Banca y Finanzas</option>
                                <option value="manufactura">Manufactura</option>
                                <option value="tecnologia">Tecnología</option>
                                <option value="otros">Otros</option>
                            </select>
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Años de Operación:</label>
                            <input type="number" name="aniosOperacion" class="step2-input" step="0.5">
                        </div>
                        <div class="form-group">
                            <label class="required">Número de Empleados:</label>
                            <input type="number" name="numeroEmpleados" class="step2-input">
                        </div>
                    </div>
                    <div class="form-group">
                        <label>Descripción del Negocio:</label>
                        <textarea name="descripcionNegocio" class="step2-input" rows="3"></textarea>
                    </div>
                </div>
            </div>
            
            <!-- Panel 3 -->
            <div id="panel-3" class="wizard-step" style="display: none;">
                <div class="form-section">
                    <h3>Información Financiera - Año 1</h3>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Total Ingresos:</label>
                            <input type="number" name="ingresosAño1" class="step3-input" step="0.01">
                        </div>
                        <div class="form-group">
                            <label class="required">Total Costos:</label>
                            <input type="number" name="costosAño1" class="step3-input" step="0.01">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Total Gastos:</label>
                            <input type="number" name="gastosAño1" class="step3-input" step="0.01">
                        </div>
                        <div class="form-group">
                            <label class="required">Activos:</label>
                            <input type="number" name="activosAño1" class="step3-input" step="0.01">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Pasivos:</label>
                            <input type="number" name="pasivosAño1" class="step3-input" step="0.01">
                        </div>
                        <div class="form-group">
                            <label class="required">Patrimonio:</label>
                            <input type="number" name="patrimonioAño1" class="step3-input" step="0.01">
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Panel 4 -->
            <div id="panel-4" class="wizard-step" style="display: none;">
                <div class="form-section">
                    <h3>Información Financiera - Año 2</h3>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Total Ingresos:</label>
                            <input type="number" name="ingresosAño2" class="step4-input" step="0.01">
                        </div>
                        <div class="form-group">
                            <label class="required">Total Costos:</label>
                            <input type="number" name="costosAño2" class="step4-input" step="0.01">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Total Gastos:</label>
                            <input type="number" name="gastosAño2" class="step4-input" step="0.01">
                        </div>
                        <div class="form-group">
                            <label class="required">Activos:</label>
                            <input type="number" name="activosAño2" class="step4-input" step="0.01">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="required">Pasivos:</label>
                            <input type="number" name="pasivosAño2" class="step4-input" step="0.01">
                        </div>
                        <div class="form-group">
                            <label class="required">Patrimonio:</label>
                            <input type="number" name="patrimonioAño2" class="step4-input" step="0.01">
                        </div>
                    </div>
                    <hr>
                    <div class="form-group">
                        <label class="required">Monto Solicitado:</label>
                        <input type="number" name="monto" class="step4-input" step="0.01">
                    </div>
                </div>
            </div>
            
            <div class="wizard-navigation">
                <button type="button" id="prevBtn" class="btn btn-cancelar" style="display:none;">◀ Anterior</button>
                <button type="button" id="nextBtn" class="btn btn-nuevo">Siguiente ▶</button>
                <button type="submit" id="submitBtn" class="btn btn-aprobado" style="display:none;">Registrar</button>
                <button type="button" id="cancelBtn" class="btn btn-eliminar" onclick="window.location.href='${pageContext.request.contextPath}/clientes'">Cancelar</button>
            </div>
        </form>
    </div>
    
    <script src="${pageContext.request.contextPath}/resources/js/toast.js"></script>
    <script>
        let currentStep = 1;
        const totalSteps = 4;
        
        function showStep(step) {
            // Ocultar todos los paneles
            for (let i = 1; i <= totalSteps; i++) {
                const panel = document.getElementById('panel-' + i);
                if (panel) panel.style.display = 'none';
            }
            // Mostrar el panel actual
            const activePanel = document.getElementById('panel-' + step);
            if (activePanel) activePanel.style.display = 'block';
            
            // Actualizar los círculos de pasos
            const steps = document.querySelectorAll('.step');
            steps.forEach((stepDiv, index) => {
                const stepNum = index + 1;
                stepDiv.classList.remove('active', 'completed');
                if (stepNum < step) {
                    stepDiv.classList.add('completed');
                } else if (stepNum === step) {
                    stepDiv.classList.add('active');
                }
            });
            
            // Botones
            const prevBtn = document.getElementById('prevBtn');
            const nextBtn = document.getElementById('nextBtn');
            const submitBtn = document.getElementById('submitBtn');
            if (prevBtn) prevBtn.style.display = step === 1 ? 'none' : 'inline-block';
            if (nextBtn) nextBtn.style.display = step === totalSteps ? 'none' : 'inline-block';
            if (submitBtn) submitBtn.style.display = step === totalSteps ? 'inline-block' : 'none';
        }
        
        function validateStep(step) {
            const inputs = document.querySelectorAll(`.step${step}-input`);
            let valid = true;
            inputs.forEach(input => {
                if (!input.value.trim()) {
                    valid = false;
                    input.style.borderColor = '#D3544E';
                } else {
                    input.style.borderColor = '#ddd';
                }
            });
            if (!valid && typeof Toast !== 'undefined') {
                Toast.show('⚠️ Complete todos los campos requeridos', 'warning');
            }
            return valid;
        }
        
        function changeStep(delta) {
            if (delta > 0 && !validateStep(currentStep)) {
                return;
            }
            const newStep = currentStep + delta;
            if (newStep >= 1 && newStep <= totalSteps) {
                currentStep = newStep;
                showStep(currentStep);
            }
        }
        
        document.getElementById('prevBtn').onclick = () => changeStep(-1);
        document.getElementById('nextBtn').onclick = () => changeStep(1);
        
        document.getElementById('wizardForm').onsubmit = function(e) {
            if (!validateStep(4)) {
                e.preventDefault();
                return false;
            }
            
            // Recolectar datos (igual que antes)
            const formData = {
                cliente: {
                    tipo_documento: document.querySelector('select[name="tipo_documento"]')?.value || '',
                    documento: document.querySelector('input[name="documento"]')?.value || '',
                    nombres: document.querySelector('input[name="nombres"]')?.value || '',
                    apellidos: document.querySelector('input[name="apellidos"]')?.value || '',
                    correo: document.querySelector('input[name="correo"]')?.value || '',
                    telefono: document.querySelector('input[name="telefono"]')?.value || ''
                },
                infoEmpresarial: {
                    tipoPersona: document.querySelector('select[name="tipoPersona"]')?.value || '',
                    sector: document.querySelector('select[name="sector"]')?.value || '',
                    aniosOperacion: document.querySelector('input[name="aniosOperacion"]')?.value || '',
                    numeroEmpleados: document.querySelector('input[name="numeroEmpleados"]')?.value || '',
                    descripcionNegocio: document.querySelector('textarea[name="descripcionNegocio"]')?.value || ''
                },
                infoFinancieraAño1: {
                    totalIngresos: document.querySelector('input[name="ingresosAño1"]')?.value || '',
                    totalCostos: document.querySelector('input[name="costosAño1"]')?.value || '',
                    totalGastos: document.querySelector('input[name="gastosAño1"]')?.value || '',
                    activos: document.querySelector('input[name="activosAño1"]')?.value || '',
                    pasivos: document.querySelector('input[name="pasivosAño1"]')?.value || '',
                    patrimonio: document.querySelector('input[name="patrimonioAño1"]')?.value || ''
                },
                infoFinancieraAño2: {
                    totalIngresos: document.querySelector('input[name="ingresosAño2"]')?.value || '',
                    totalCostos: document.querySelector('input[name="costosAño2"]')?.value || '',
                    totalGastos: document.querySelector('input[name="gastosAño2"]')?.value || '',
                    activos: document.querySelector('input[name="activosAño2"]')?.value || '',
                    pasivos: document.querySelector('input[name="pasivosAño2"]')?.value || '',
                    patrimonio: document.querySelector('input[name="patrimonioAño2"]')?.value || ''
                },
                montoSolicitado: document.querySelector('input[name="monto"]')?.value || ''
            };
            
            document.getElementById('jsonData').value = JSON.stringify(formData);
            return true;
        };
        
        // Inicializar
        showStep(1);
    </script>
</body>
</html>