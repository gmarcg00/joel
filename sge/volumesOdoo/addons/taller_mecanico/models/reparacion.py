from odoo import models, fields, api

class Reparacion(models.Model):
    _name = 'taller.reparacion'
    _description = 'Reparación de vehículo'

    fecha_inicio = fields.Date(string='Fecha de inicio', required=True)
    fecha_fin = fields.Date(string='Fecha de fin')
    descripcion = fields.Text(string='Descripción')

    estado = fields.Selection(
        selection=[
            ('borrador', 'Borrador'),
            ('en_curso', 'En curso'),
            ('finalizada', 'Finalizada')
        ],
        string='Estado',
        default='borrador',
        required=True
    )

    coste_total = fields.Float(
        string='Coste total',
        compute='_compute_coste_total',
        store=True
    )

    vehiculo_id = fields.Many2one(
        comodel_name='taller.vehiculo',
        string='Vehículo',
        required=True,
        ondelete='cascade'
    )

    pieza_ids = fields.Many2many(
        comodel_name='taller.pieza',
        relation='taller_reparacion_pieza_rel',
        column1='reparacion_id',
        column2='pieza_id',
        string='Piezas'
    )

    tecnico_id = fields.Many2one(
        comodel_name='res.users',
        string='Técnico'
    )

    @api.depends('pieza_ids', 'pieza_ids.precio_unitario')
    def _compute_coste_total(self):
        for record in self:
            record.coste_total = sum(record.pieza_ids.mapped('precio_unitario'))

    def action_abrir_reparacion(self):
        for record in self:
            record.estado = 'en_curso'

    def action_cerrar_reparacion(self):
        for record in self:
            record.estado = 'finalizada'

    def action_reabrir_reparacion(self):
        for record in self:
            record.estado = 'borrador'